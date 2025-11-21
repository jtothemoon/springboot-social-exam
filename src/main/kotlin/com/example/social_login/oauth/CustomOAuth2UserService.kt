package com.example.social_login.oauth

import com.example.social_login.domain.Provider
import com.example.social_login.domain.Role
import com.example.social_login.domain.User
import com.example.social_login.repository.UserRepository
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest
import org.springframework.security.oauth2.core.user.OAuth2User
import org.springframework.stereotype.Service

@Service
class CustomOAuth2UserService(
    private val userRepository: UserRepository
) : DefaultOAuth2UserService() {
    override fun loadUser(userRequest: OAuth2UserRequest): OAuth2User {
        val oAuth2User = super.loadUser(userRequest)

        val registrationId = userRequest.clientRegistration.registrationId
        val userInfo = getOAuth2UserInfo(registrationId, oAuth2User.attributes)

        val provider = Provider.valueOf(userInfo.getProvider().uppercase())
        val providerId = userInfo.getProviderId()

        val user = userRepository.findByProviderAndProviderId(provider, providerId)
            .map { it.update(userInfo.getName()) }
            .orElse(
                User(
                    email = userInfo.getEmail(),
                    name = userInfo.getName(),
                    provider = provider,
                    providerId = providerId,
                    role = Role.USER
                )
            )

        userRepository.save(user)

        return CustomOAuth2User(user, oAuth2User.attributes)
    }

    private fun getOAuth2UserInfo(registrationId: String, attributes: Map<String, Any>): OAuth2UserInfo {
        return when (registrationId) {
            "google" -> GoogleOAuth2UserInfo(attributes)
            "kakao" -> KakaoOAuth2UserInfo(attributes)
            else -> throw IllegalArgumentException("지원하지 않는 OAuth2 Provider입니다 : $registrationId")
        }
    }
}


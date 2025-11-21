package com.example.social_login.oauth

class KakaoOAuth2UserInfo (
    private val attributes: Map<String, Any>
) : OAuth2UserInfo {
    override fun getProviderId(): String {
        return attributes["id"]?.toString() ?: throw IllegalStateException("카카오 ID를 찾을 수 없습니다")
    }

    override fun getProvider(): String {
        return "kakao"
    }

    override fun getEmail(): String {
        val kakaoAccount = attributes["kakaoAccount"] as? Map<*, *>
        return kakaoAccount?.get("email") as? String
            ?: "no-email-${getProviderId()}@kakao.user"
    }

    override fun getName(): String {
        val properties = attributes["properties"] as Map<*, *>
        return properties["nickname"] as String
    }
}
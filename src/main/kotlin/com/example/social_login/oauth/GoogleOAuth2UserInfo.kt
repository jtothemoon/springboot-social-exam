package com.example.social_login.oauth

class GoogleOAuth2UserInfo (
    private val attributes: Map<String, Any>,
) : OAuth2UserInfo {

    override fun getProviderId(): String {
        return attributes["sub"] as String
    }

    override fun getProvider(): String {
        return "google"
    }

    override fun getEmail(): String {
        return attributes["email"] as String
    }

    override fun getName(): String {
        return attributes["name"] as String
    }
}
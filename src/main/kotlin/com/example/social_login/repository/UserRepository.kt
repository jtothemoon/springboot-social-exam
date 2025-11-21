package com.example.social_login.repository

import com.example.social_login.domain.Provider
import com.example.social_login.domain.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface UserRepository : JpaRepository<User, Long> {
    fun findByEmail(email: String): Optional<User>

    fun findByProviderAndProviderId(provider: Provider, providerId: String): Optional<User>
}
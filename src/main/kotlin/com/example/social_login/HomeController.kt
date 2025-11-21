package com.example.social_login

import com.example.social_login.oauth.CustomOAuth2User
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping

@Controller
class HomeController {

    @GetMapping("/")
    fun index(): String{
        return "index"
    }

    @GetMapping("/login")
    fun login(): String{
        return "login"
    }

    @GetMapping("/home")
    fun home(@AuthenticationPrincipal customOAuth2User: CustomOAuth2User, model: Model): String{
        val user = customOAuth2User.getUser()

        model.addAttribute("name", user.name)
        model.addAttribute("email", user.email)
        model.addAttribute("provider", user.provider.name)
        model.addAttribute("role", user.role.name)

        return "home"
    }
}
package com.sandyflat.OAuthImplementation.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public")
    public String publicApi(){
        return "This is a public API.";
    }

    @GetMapping("/auth/google")
    public String privateApi(OAuth2AuthenticationToken token) {
        return "Authenticated " + token.getPrincipal().getAttributes().get("name")   // returns logged in user name and email
                + " "
                + token.getPrincipal().getAttributes().get("email");
    }

    @GetMapping("/logout")
    public String logout (HttpServletRequest request, HttpServletResponse response){
        // Invalidate Spring session
        request.getSession().invalidate();

        // Optional: clear app cookies (like JSESSIONID)
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                cookie.setMaxAge(0);
                cookie.setValue(null);
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }
        return "You are logged out from the app!";
    }
}

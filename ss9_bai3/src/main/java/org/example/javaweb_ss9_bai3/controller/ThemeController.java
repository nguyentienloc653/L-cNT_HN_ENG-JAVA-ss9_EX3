package org.example.javaweb_ss9_bai3.controller;


import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme,
                              HttpServletResponse response) {

        Cookie cookie = new Cookie("theme", theme);

        // 30 ngày = 30 * 24 * 60 * 60 giây
        cookie.setMaxAge(30 * 24 * 60 * 60);

        // Áp dụng cho toàn bộ website
        cookie.setPath("/");

        // Bật cờ chống XSS đọc cookie bằng JavaScript
        cookie.setHttpOnly(true);

        response.addCookie(cookie);

        return "redirect:/home";
    }
}

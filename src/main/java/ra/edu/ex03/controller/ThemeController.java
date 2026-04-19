package ra.edu.ex03.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class ThemeController {

    @PostMapping("/change-theme")
    public String changeTheme(@RequestParam("theme") String theme, HttpServletResponse response) {
        // Tạo cookie lưu theme
        Cookie cookie = new Cookie("theme", theme);

        // 30 ngày = 60 * 60 * 24 * 30
        cookie.setMaxAge(60 * 60 * 24 * 30);

        // Chặn JS truy cập (chống XSS)
        cookie.setHttpOnly(true);

        // chỉ gửi qua HTTPS
        cookie.setSecure(true);

        cookie.setPath("/");

        // Gửi cookie về client
        response.addCookie(cookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String homePage(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model
    ) {
        // Đưa theme vào view
        model.addAttribute("theme", theme);

        return "home-page";
    }
}

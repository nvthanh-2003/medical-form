package com.codegym.medicalform.controller;

import com.codegym.medicalform.model.Declaration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/declaration")
public class DeclarationController {

    // Dữ liệu giả lập để hiển thị option trong Form
    @ModelAttribute("genderList")
    public List<String> getGenders() {
        return Arrays.asList("Nam", "Nữ", "Khác");
    }

    @ModelAttribute("birthYears")
    public List<Integer> getBirthYears() {
        // Tạo list năm sinh từ 1900 đến nay để bind lên thẻ select
        return Arrays.asList(1990, 1991, 1992, 1993, 1994, 1995); // Có thể dùng vòng lặp tự động add
    }

    // 1. Hiển thị form tờ khai y tế trống
    @GetMapping({"", "/form"})
    public String showForm(Model model) {
        model.addAttribute("declaration", new Declaration());
        return "form"; // Nếu file form.html nằm ngay trong thư mục views
    }

    // 2. Xử lý khi người dùng ấn nút "GỬI TỜ KHAI"
    @PostMapping("/save")
    public String saveDeclaration(@ModelAttribute("declaration") Declaration declaration, Model model) {
        if (declaration.getName() == null || declaration.getName().trim().isEmpty()) {
            model.addAttribute("error", "Vui lòng điền đầy đủ thông tin bắt buộc!");
            return "form";
        }

        model.addAttribute("declaration", declaration);
        return "view"; // Trỏ trực tiếp đến file view.html nằm trong thư mục views
    }
}
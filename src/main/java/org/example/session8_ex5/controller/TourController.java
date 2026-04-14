package org.example.session8_ex5.controller;
import jakarta.validation.Valid;
import org.example.session8_ex5.dto.TourDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller @RequestMapping("/tour")
public class TourController {
    @GetMapping("/create")
    public String showForm(Model model) {
        model.addAttribute("tourDto", new TourDto());
        return "create-tour";
    }
    @PostMapping("/create")
    public String saveTour(@Valid @ModelAttribute("tourDto") TourDto tourDto, BindingResult result) {
        if (result.hasErrors()) return "create-tour";
        return "redirect:/tour/success";
    }
}
package org.example.secu.controller;

import lombok.RequiredArgsConstructor;
import org.example.secu.domain.dto.CustomUserDetails;
import org.example.secu.domain.entity.CommentEntity;
import org.example.secu.domain.service.CommentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.nio.file.AccessDeniedException;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {
    private final CommentService commentService;

    @GetMapping
    public String page(Model model) {
        model.addAttribute("data", commentService.findAll());
        model.addAttribute("admin", true);
        return "comment/page";
    }
 }

package org.example.blog.demos.controller;

import org.example.blog.demos.entity.Post;
import org.example.blog.demos.repository.PostRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
/**
 * @Date 1/6/2026  10:40 PM
 * @Version 1.0
 */

@Controller
public class PostController {
    private final PostRepository repo;

    public PostController(PostRepository repo) {
        this.repo = repo;
    }

    // 文章列表
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", repo.findAll().stream()
                .sorted((a,b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .toList());
        return "index";
    }

    // 详情
    @GetMapping("/posts/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Post post = repo.findById(id).orElseThrow();
        model.addAttribute("post", post);
        return "post-detail";
    }

    // 新建页面
    @GetMapping("/posts/new")
    public String newPost(Model model) {
        model.addAttribute("post", new Post());
        model.addAttribute("mode", "create");
        return "post-form";
    }

    // 新建提交
    @PostMapping("/posts")
    public String create(@ModelAttribute Post post) {
        repo.save(post);
        return "redirect:/";
    }

    // 编辑页面
    @GetMapping("/posts/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        Post post = repo.findById(id).orElseThrow();
        model.addAttribute("post", post);
        model.addAttribute("mode", "edit");
        return "post-form";
    }

    // 编辑提交
    @PostMapping("/posts/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Post form) {
        Post post = repo.findById(id).orElseThrow();
        post.setTitle(form.getTitle());
        post.setContent(form.getContent());
        repo.save(post);
        return "redirect:/posts/" + id;
    }

    // 删除
    @PostMapping("/posts/{id}/delete")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}

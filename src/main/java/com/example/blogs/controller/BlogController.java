package com.example.blogs.controller;

import com.example.blogs.entity.Blog;
import com.example.blogs.service.BlogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/blogs")
public class BlogController {
    final private BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }
    @GetMapping
    public List<Blog> getAllBlogs(){
        return blogService.getAllBlogs();
    }
    @PostMapping
    public ResponseEntity<Blog> createBlog(@RequestBody Blog blog){
        return ResponseEntity.status(HttpStatus.CREATED).body(blogService.saveBlog(blog));
    }
    @GetMapping("/{id}")
    public Blog getABlog(@PathVariable String id){
        return blogService.getBlogById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Blog updateBlog(@PathVariable String id, @RequestBody Blog blog){
        blogService.getBlogById(id).orElseThrow();
        blog.setId(id);
        return blogService.saveBlog(blog);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBlog(@PathVariable String id){
        blogService.getBlogById(id).orElseThrow();
        blogService.deleteBlogById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
    }
}
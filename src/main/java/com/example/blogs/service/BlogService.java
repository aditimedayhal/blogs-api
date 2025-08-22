package com.example.blogs.service;

import com.example.blogs.entity.Blog;
import com.example.blogs.repository.BlogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogService {
    final private BlogRepository blogRepository;

    public BlogService(BlogRepository blogRepository) {
        this.blogRepository = blogRepository;
    }
    public List<Blog> getAllBlogs(){
        return blogRepository.findAll();
    }
    public Blog saveBlog(Blog blog){
        return blogRepository.save(blog);
    }
    public Optional<Blog> getBlogById(String id){
        return blogRepository.findById(id);
    }
    public void deleteBlogById(String id){
        blogRepository.deleteById(id);
    }
}

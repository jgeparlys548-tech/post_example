package org.example.blog.demos.repository;



import org.example.blog.demos.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * @Date 1/6/2026  10:39 PM
 * @Version 1.0
 */

public interface PostRepository extends JpaRepository<Post, Long> {
}

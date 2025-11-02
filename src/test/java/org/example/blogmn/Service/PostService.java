package org.example.blogmn.Service;

import org.example.blogmn.Model.Post;
import java.util.List;

public interface PostService {

    Post createPost(Post post);

    List<Post> getAllPosts();

    Post getPostById(String id);

    Post updatePost(String id, Post updatedPost);

    void deletePost(String id);
}
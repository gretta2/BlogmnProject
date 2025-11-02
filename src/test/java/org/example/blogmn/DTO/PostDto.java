package org.example.blogmn.DTO;

import lombok.Data;

@Data
public class PostDto {
    private String id;
    private String title;
    private String content;
    private String author;
}
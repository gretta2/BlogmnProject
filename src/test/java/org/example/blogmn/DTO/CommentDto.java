package org.example.blogmn.DTO;

import lombok.Data;

@Data
public class CommentDto {
    private String id;
    private String name;
    private String email;
    private String body;
}

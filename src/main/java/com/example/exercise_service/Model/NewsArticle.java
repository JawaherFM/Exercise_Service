package com.example.exercise_service.Model;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class NewsArticle {

    @NotEmpty(message = "ID can't be Empty")
    private String id;

    @NotEmpty(message = "Title can't be Empty")
    @Size(max = 100,message = "title should be 100 or less")
    private String title;

    @NotEmpty(message = "author can't be Empty")
    @Size(min = 5,max = 20,message = "author should be 5 - 20 ")
    private String author;

    @NotEmpty(message = "content can't be Empty")
    @Size(min = 200,message = "content should be at least 200")
    private String content;

    @NotEmpty(message = "category can't be Empty")
    @Pattern(regexp = "^(politics|sports|technology)$",message = "category must be 'politics' or  'sports' or 'technology' only ")
    private String category;

    @NotEmpty(message = "image Url can't be Empty")
    private String  imageUrl;


    private boolean isPublished = false;

    @FutureOrPresent(message = "Date must be valid in present or future.")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publishDate;



}

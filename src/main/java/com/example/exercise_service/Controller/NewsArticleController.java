package com.example.exercise_service.Controller;


import com.example.exercise_service.Api.ApiResponse;
import com.example.exercise_service.Model.NewsArticle;
import com.example.exercise_service.Service.NewsArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
public class NewsArticleController {

    private final NewsArticleService  newsArticleService;




    // get
    @GetMapping("/get")
    public ResponseEntity<?> getNews(){
        ArrayList<NewsArticle> newsArticleArrayList = newsArticleService.getNews();
        return ResponseEntity.status(200).body(newsArticleArrayList);
    }


    // add
    @PostMapping("/add")
    public ResponseEntity<?> addNews(@RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(newsArticle.isPublished()){
            return ResponseEntity.status(400).body(new ApiResponse("Published should be false"));
        }

        newsArticleService.addNews(newsArticle);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    // put update
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateNews(@PathVariable String id, @RequestBody @Valid NewsArticle newsArticle, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean iaUpdated = newsArticleService.updateNews(id,newsArticle);
        if(iaUpdated){
            return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }

    // delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteNews(@PathVariable String id){
        boolean isDeleted = newsArticleService.deleteNews(id);
        if(isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Article deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Article not found"));
    }


    // 5. publish
    @PutMapping("/publishNews/{id}")
    public ResponseEntity<?> publishNews(@PathVariable String id){
        int isNewsPublished = newsArticleService.publishNews(id);

        switch (isNewsPublished){
            case 1:
                return ResponseEntity.status(400).body(new ApiResponse("News not found"));

            case 2:
                return ResponseEntity.status(400).body(new ApiResponse("News it is already published"));

            case 3:
                return ResponseEntity.status(200).body(new ApiResponse("News Publish successfully"));

            default:
                return ResponseEntity.status(400).body(new ApiResponse("News not found"));
        }

    }


    // 6. get all published news articles
    @GetMapping("/get-all-published-news")
    public ResponseEntity<?> getNewsPublished(){
        ArrayList<NewsArticle> newsPublishedArray = newsArticleService.getNewsPublished();
        if(newsPublishedArray.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No News has been published yet"));
        }
        return ResponseEntity.status(200).body(newsPublishedArray);
    }

    // 7. get news article by category // politics|sports|technology
    @GetMapping("/get-news-by-category/{category}")
    public ResponseEntity<?> newsByCategory(@PathVariable String category){

        if(   !(category.equals("politics")) && !(category.equals("sports") ) &&   !(category.equals("technology")) ) {
            return ResponseEntity.status(400).body(new ApiResponse("Invalid, category must be 'politics' or  'sports' or 'technology' only"));
        }
//
        ArrayList<NewsArticle> newsCategory = newsArticleService.newsByCategory(category);

        if(newsCategory.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("No News in this category"));
        }
        return ResponseEntity.status(200).body(newsCategory);
    }



}

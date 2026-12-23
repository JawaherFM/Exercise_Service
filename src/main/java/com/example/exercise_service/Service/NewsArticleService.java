package com.example.exercise_service.Service;


import com.example.exercise_service.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class NewsArticleService {

    ArrayList<NewsArticle> newsArticleArrayList = new ArrayList<>();

    // get
    public ArrayList<NewsArticle> getNews(){
        return newsArticleArrayList;
    }

    // add
    public void addNews(NewsArticle newsArticle){
        newsArticleArrayList.add(newsArticle);
    }

    // update
    public boolean updateNews(String id, NewsArticle newsArticle){
        for(int i = 0; i<newsArticleArrayList.size();i++){
            if(newsArticleArrayList.get(i).getId().equals(id)){
                newsArticleArrayList.set(i,newsArticle);
                return true;
            }
        }
        return false;
    }

    // delete
    public boolean deleteNews(String id){
        for(int i = 0; i< newsArticleArrayList.size();i++){
            if(newsArticleArrayList.get(i).getId().equals(id)){
                newsArticleArrayList.remove(i);
                return true;
            }
        }
        return false;
    }


    // 5. publish
    public int publishNews(String id){
        for (NewsArticle  news: newsArticleArrayList){
            if(news.getId().equals(id)){
                if(    !(news.isPublished())  ){
                    news.setPublished(true);
                    return 3;
                }else{
                    return 2;

                }
            }
        }
        return 1;
    }



    // 6. get all published news articles
    public ArrayList<NewsArticle> getNewsPublished(){
        ArrayList<NewsArticle> newsArticlePublished = new ArrayList<>();
        for (NewsArticle  news: newsArticleArrayList){
            if(news.isPublished()){
                newsArticlePublished.add(news);
            }
        }
        return newsArticlePublished;
    }


    // 7. get news article by category
    public ArrayList<NewsArticle> newsByCategory(String category){
        ArrayList<NewsArticle> newsArticleCategory = new ArrayList<>();
        for (NewsArticle  news: newsArticleArrayList){
            if(news.getCategory().equals(category)){
                newsArticleCategory.add(news);
            }
        }
        return newsArticleCategory;
    }




}

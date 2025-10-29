package com.crio.xnews;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.core.type.TypeReference;

public class NewsParser {
    private static final ObjectMapper objectMapper = new ObjectMapper();
// TODO: CRIO_TASK_MODULE_PROJECT
// Deserialize JSON String representing the response from the News API and 
// then return the list of NewsArticle objects contained in the response.

    public static List<NewsArticle> parse(String json) throws IOException {
       try{
        List<NewsArticle> ans = new ArrayList<>();
        JsonNode res = objectMapper.readTree(json);
        JsonNode articleNodes = res.path("articles");
        String articles = articleNodes.toString();
        ans = objectMapper.readValue(articles,new TypeReference<List<NewsArticle>>(){});
        return ans;
       }
       catch (JsonProcessingException e){
        throw new IOException("Failed to parse news articles", e);
       }
    }
}
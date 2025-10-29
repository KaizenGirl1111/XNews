package com.crio.xnews;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


// TODO: CRIO_TASK_MODULE_PROJECT
// Declare variables for the fields: "title","description","author","url","publishedAt" & "content." Ignore any other fields.
// Utilize your IDE to generate getters and setters for these variables.
// Use your IDE to generate the toString method to create a string representation of the variables.
@JsonIgnoreProperties(ignoreUnknown=true)
public class NewsArticle {
    @JsonProperty("title")
    private String title;
    @JsonProperty("description")
    private String description;
    @JsonProperty("author")
    private String author;
    @JsonProperty("url")
    private String url;
    @JsonProperty("publishedAt")
    private String publishedAt;
    @JsonProperty("content")
    private String content;
    
    public void setTitle(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public String getAuthor(){
        return author;
    }

    public void setUrl(String url){
        this.url = url;
    }

    public String getUrl(){
        return url;
    }

    public void setContent(String content){
        this.content = content;
    }

    public String getContent(){
        return content;
    }

    public void setPublishedAt(String publishedAt){
        this.publishedAt = publishedAt;
    }

    public String getPublishedAt(){
        return publishedAt;
    }

    public String toString(){
        return "{"
        +"title='"+title+'\''+
        ", description='"+description+'\''
        +", author='"+author+'\''+
        ", url='"+url+'\''+
        ", publishedAt='"+publishedAt+'\''+
        ", content='"+content+'\''+
        "}";
    }
}

package com.example.lonelytwitter;

import androidx.annotation.NonNull;

import java.util.Date;
public abstract class Tweet  implements Tweetable{
    private Date date;
    private String message;

    public Tweet (String message) {
        this.date=new Date ();
        this.message=message;

    }
    public Tweet(Date date, String message){
        this.date=date;
        this.message=message;
    }

    public Date getDate(){
        return date;
    }

    public String getMessage(){
        return message;
    }
    public void setDate(Date date){
        this.date=date;
    }

    public void  setMessage (String message){
        this.message=message;
    }

    public abstract boolean isImportant();

}

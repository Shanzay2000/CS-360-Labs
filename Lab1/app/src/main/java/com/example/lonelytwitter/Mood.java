package com.example.lonelytwitter;

import java.util.Date;

public abstract class Mood {
    private Date date;

    public Date getDate() {
        return date;
    }

    public Mood(Date date) {
        this.date = date;
    }

    public Mood() {
        this.date = new Date();
    }
    public void setDate(Date date) {
        this.date = date;
    }
    public abstract String getMood();
}

package com.WorkOfTheDay.WorkOfTheDay;

public class WorkOfTheDay {
    int day;
    String work;

    public WorkOfTheDay(int day, String work) {
        this.day = day;
        this.work = work;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }
}

package com.omaraliya;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext("com.omaraliya");

        Song song = context.getBean(Song.class);

        System.out.println(song.getTitle());
        System.out.println(song.getArtist());
        System.out.println(song.getYear());
    }
}

package uz.syncoder.lab.day01;

import jakarta.annotation.PostConstruct;

public class Parrot {

    public Parrot() {
        System.out.println("Parrot: constructor");
    }

    @PostConstruct
    void init() {
        System.out.println("Parrot: @PostConstruct");
    }
}

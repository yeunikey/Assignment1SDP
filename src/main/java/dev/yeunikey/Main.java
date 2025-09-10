package dev.yeunikey;

import dev.yeunikey.models.Car;
import dev.yeunikey.models.Report;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Car car = new Car.Builder()
                .model("BMW 5 series, 520, G30")
                .speed(500)
                .type("sedan")
                .year(2023)
                .build();

        System.out.println(car);

        Report report = new Report.Builder()
                .title("Cheating on Faceit")
                .senderId(-12040124)
                .content(Arrays.asList(
                        "Hello!",
                        "My friend cheating on Faceit."
                ))
                .build();

        System.out.println(report);

    }

}
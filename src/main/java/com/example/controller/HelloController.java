package com.example.controller;

import io.micronaut.context.annotation.ConfigurationProperties;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Produces;
import jdk.jfr.StackTrace;
import lombok.Data;

@Data
@ConfigurationProperties("cont")
@Controller("/hello")
public class HelloController {

    String value;

    @Get
    @Produces(MediaType.TEXT_PLAIN)
    public String index() {

        return value;
    }
}
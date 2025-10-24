package com.tcs.Crud.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tcs.Crud.entity.MovieEntity;
import com.tcs.Crud.repository.MovieRepository;


@Controller
public class MovieController {

    @Autowired
    private MovieRepository repo;

    @GetMapping("/")
    public String home(Model model) {
        List<MovieEntity> movies = repo.findAll();
        model.addAttribute("movies", movies);
        return "index"; // loads templates/index.html
    }
}

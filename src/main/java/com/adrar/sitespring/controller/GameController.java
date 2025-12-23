package com.adrar.sitespring.controller;

import com.adrar.sitespring.entity.Game;
import com.adrar.sitespring.service.ConsoleService;
import com.adrar.sitespring.service.GameService;
import lombok.AllArgsConstructor;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@AllArgsConstructor
public class GameController {

    private GameService gameService;
    private ConsoleService consoleService;

    @GetMapping("/games")
    public String showGames(Model model) {
        List<Game> games = (List<Game>) gameService.findAllGames();
        model.addAttribute("games", games);
        return "showAllGames";
    }

    @GetMapping("/game/add")
    public String showGame(Model model)
    {
        model.addAttribute("game", new Game());
        model.addAttribute("consoles", consoleService.findAllConsoles());
        return "addGame";
    }

    @PostMapping("/game")
    public String addGame(@ModelAttribute("game") Game game, Model  model)
    {
       gameService.addGame(game);
        return "redirect:/games";
    }
}

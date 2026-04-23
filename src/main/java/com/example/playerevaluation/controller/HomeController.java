package com.example.playerevaluation.controller;

import com.example.playerevaluation.entity.Indexer;
import com.example.playerevaluation.entity.Player;
import com.example.playerevaluation.entity.PlayerIndex;
import com.example.playerevaluation.repo.IndexerRepo;
import com.example.playerevaluation.repo.PlayerIndexRepo;
import com.example.playerevaluation.repo.PlayerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final PlayerRepo playerRepo;
    private final IndexerRepo indexerRepo;
    private final PlayerIndexRepo playerIndexRepo;

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("list", playerIndexRepo.findAll());
        model.addAttribute("indexes", indexerRepo.findAll());
        return "index";
    }

    @PostMapping("/add")
    public String add(@RequestParam String name,
                      @RequestParam String age,
                      @RequestParam Integer indexId,
                      @RequestParam Float value){

        Player player = new Player();
        player.setName(name);
        player.setFullName(name);
        player.setAge(age);
        playerRepo.save(player);

        Indexer indexer = (Indexer) indexerRepo.findById(indexId).orElse(null);

        if(value < indexer.getValueMin() || value > indexer.getValueMax()){
            return "redirect:/";
        }

        PlayerIndex pi = new PlayerIndex();
        pi.setPlayer(player);
        pi.setIndexer(indexer);
        pi.setValue(value);

        playerIndexRepo.save(pi);

        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id){
        playerIndexRepo.deleteById(id);
        return "redirect:/";
    }
}
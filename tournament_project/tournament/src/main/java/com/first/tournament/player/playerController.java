package com.first.tournament.player;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Tells Spring that this class will handle HTTP requests (@Controller) and will return JSON( @ResponseBody).Hence,RestController=@Controller+@ResponseBody
@RequestMapping(path = "v1/player") //Sets the base URL path for all endpoints in this controller.
public class playerController {

    private final playerService playerService;

    @Autowired
    public playerController(playerService playerService) {
        this.playerService = playerService;
    } //Constructor injection: Spring injects playerService when creating the controller.
    @GetMapping
    public List<player> getPlayers(@RequestParam(required=false)String name,
                                   @RequestParam(required=false)String team,
                                   @RequestParam(required=false)String position) {
        if(name!=null && team!=null)
            return playerService.getPlayerByTeamAndName(team,name);
        else if(team!=null && position!=null)
            return playerService.getPlayerByTeamAndPosition(team,position);
        else if(name!=null)
            return playerService.getPlayerByName(name);
        else if(position!=null)
            return playerService.getPlayerByPosition(position);
        else if(team!=null)
            return playerService.getPlayerByTeam(team);
        else return playerService.getPlayers();

    }
    @PostMapping
    public ResponseEntity<player> addPlayer(@RequestBody player player) {
        player createdPlayer=playerService.addPlayer(player);
        return new ResponseEntity<> (createdPlayer, HttpStatus.CREATED);
    }
    @PutMapping
    public ResponseEntity<player> updatePlayer(@RequestBody player player) {
        player updatedPlayer=playerService.updatePlayer(player);
        if(updatedPlayer!=null)
            return new ResponseEntity<>(updatedPlayer, HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @DeleteMapping(path="{playerName}")
    public ResponseEntity<String> deletePlayer(@PathVariable String playerName) {
        playerService.deletePlayer(playerName);
        return new ResponseEntity<>("Player Deleted",HttpStatus.OK);
    }

}

package com.first.tournament.player;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service //can use @Component as well
public class playerService {

    private final playerRepo Repo;

    @Autowired
    public playerService(playerRepo playerRepo) {
        this.Repo = playerRepo;
    }
    //Get methods
    public List<player> getPlayers(){
        return Repo.findAll();
    }
    public List<player> getPlayerByTeam(String team) {
        return Repo.findAll().stream()
                .filter(player -> player.getTeam().equals(team))
                .collect(Collectors.toList());
    }
    public List<player> getPlayerByName(String name){
        return Repo.getByName(name); //better approach-just added same method in repo
    }
    public List<player> getPlayerByPosition(String position){
        return Repo.findAll().stream()
                .filter(player -> player.getPosition() != null && player.getPosition().toLowerCase().contains(position.toLowerCase()))
                .collect(Collectors.toList());
    }
    public List<player> getPlayerByTeamAndPosition(String team, String Position){
        return Repo.findAll().stream()
                .filter(player->team.equals(player.getTeam()) && Position.equals(player.getPosition()))
                .collect(Collectors.toList());
    }
    public List<player> getPlayerByTeamAndName(String team, String name){
        return Repo.getByTeamAndName(team,name); //better approach-just added same method in repo
    }
    public player addPlayer(player player) //Adding a new player
    {
        Repo.save(player);
        return player;
    }
    public player updatePlayer(player p) //update player
    {
        Optional<player> existingPlayer= Repo.findByName(p.getName());
        if(existingPlayer.isPresent())
        {
            player updatedPlayer=existingPlayer.get();
            updatedPlayer.setName(p.getName());
            updatedPlayer.setPosition(p.getPosition());
            updatedPlayer.setTeam(p.getTeam());
            Repo.save(updatedPlayer); //.save() in Spring Data JPA either inserts a new row if the entity is new, or updates the existing row if the entity’s @Id (name in our case) already exists.
            return updatedPlayer; //the columns which we didn't set will hold old values
        }
        return null;
    }
    @Transactional //@Transactional is a Spring annotation that manages database transactions. It ensures that a method's database operations are all committed if successful, or rolled back if an error occurs—helping maintain data consistency.
    public void deletePlayer(String name) //delete player by Name
    {
        Repo.deleteByName(name);
    }
}

package com.first.tournament.player;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface playerRepo extends JpaRepository<player, String> { //player is the entity and String is the datatype of primary key of the entity

    void deleteByName(String Name);
    Optional<player> findByName(String name); //Optional handles null values
    List<player> getByName(String Name);
    List<player> getByTeamAndName(String team, String name);
}

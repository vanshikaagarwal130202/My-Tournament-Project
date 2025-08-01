package com.first.tournament.player;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="player_data")
public class player {

    @Id
    @Column(name = "player_name") //Map the 'name' field in your Java class to the 'player_name' column in your database.  Use @Column(name = "...") when field name ≠ column name.
    private String name;
    private String nation;
    private String position;
    private Integer age;
    @Column(name = "matches_played")
    private Integer mp;
    private Double goals;
    private Double assists;
    private Double penalties;
    @Column(name = "yellow_cards")
    private Double crdy;
    @Column(name = "red_cards")
    private Double crdr;
    @Column(name = "expected_goals")
    private Double xg;
    @Column(name = "expected_assists")
    private Double xag;
    @Column(name = "team_name")
    private String team;

    public player() {
    }

    public player(String name, String nation, String position, Integer age, Integer mp, Double goals, Double assists, Double penalties, Double crdy, Double crdr, Double xg, Double xag, String team) {
        this.name = name;
        this.nation = nation;
        this.position = position;
        this.age = age;
        this.mp = mp;
        this.goals = goals;
        this.assists = assists;
        this.penalties = penalties;
        this.crdy = crdy;
        this.crdr = crdr;
        this.xg = xg;
        this.xag = xag;
        this.team = team;
    }

    public player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getNation() {
        return nation;
    }

    public String getPosition() {
        return position;
    }

    public Integer getAge() {
        return age;
    }

    public Integer getMp() {
        return mp;
    }

    public Double getGoals() {
        return goals;
    }

    public Double getAssists() {
        return assists;
    }

    public Double getPenalties() {
        return penalties;
    }

    public Double getCrdy() {
        return crdy;
    }

    public Double getCrdr() {
        return crdr;
    }

    public Double getXg() {
        return xg;
    }

    public Double getXag() {
        return xag;
    }

    public String getTeam() {
        return team;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNation(String nation) {
        this.nation = nation;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setMp(Integer mp) {
        this.mp = mp;
    }

    public void setGoals(Double goals) {
        this.goals = goals;
    }

    public void setAssists(Double assists) {
        this.assists = assists;
    }

    public void setPenalties(Double penalties) {
        this.penalties = penalties;
    }

    public void setCrdy(Double crdy) {
        this.crdy = crdy;
    }

    public void setCrdr(Double crdr) {
        this.crdr = crdr;
    }

    public void setXg(Double xg) {
        this.xg = xg;
    }

    public void setXag(Double xag) {
        this.xag = xag;
    }

    public void setTeam(String team) {
        this.team = team;
    }
}

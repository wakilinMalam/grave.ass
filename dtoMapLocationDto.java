package com.graveyardmgmt.dto;

public class MapLocationDto {
    private String plotNumber;
    private Double x;
    private Double y;

    public MapLocationDto() {}

    public MapLocationDto(String plotNumber, Double x, Double y) {
        this.plotNumber = plotNumber;
        this.x = x;
        this.y = y;
    }

    // Getters and Setters
    public String getPlotNumber() { return plotNumber; }
    public void setPlotNumber(String plotNumber) { this.plotNumber = plotNumber; }

    public Double getX() { return x; }
    public void setX(Double x) { this.x = x; }

    public Double getY() { return y; }
    public void setY(Double y) { this.y = y; }
}
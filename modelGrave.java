package com.graveyardmgmt.model;

import jakarta.persistence.*;

@Entity
@Table(name = "graves")
public class Grave {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String plotNumber;

    private Double xCoordinate;
    private Double yCoordinate;

    private boolean isOccupied = false;

    @OneToOne
    @JoinColumn(name = "deceased_id")
    private Deceased deceased;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPlotNumber() { return plotNumber; }
    public void setPlotNumber(String plotNumber) { this.plotNumber = plotNumber; }

    public Double getXCoordinate() { return xCoordinate; }
    public void setXCoordinate(Double xCoordinate) { this.xCoordinate = xCoordinate; }

    public Double getYCoordinate() { return yCoordinate; }
    public void setYCoordinate(Double yCoordinate) { this.yCoordinate = yCoordinate; }

    public boolean isOccupied() { return isOccupied; }
    public void setOccupied(boolean occupied) { isOccupied = occupied; }

    public Deceased getDeceased() { return deceased; }
    public void setDeceased(Deceased deceased) { this.deceased = deceased; }
}
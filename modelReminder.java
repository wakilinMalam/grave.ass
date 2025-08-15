package com.graveyardmgmt.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reminders")
public class Reminder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "deceased_id", nullable = false)
    private Deceased deceased;

    private LocalDateTime visitTime;
    private String note;
    private Boolean isRecurring = false;

    @Enumerated(EnumType.STRING)
    private Frequency frequency;

    private Boolean notified = false;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Deceased getDeceased() { return deceased; }
    public void setDeceased(Deceased deceased) { this.deceased = deceased; }

    public LocalDateTime getVisitTime() { return visitTime; }
    public void setVisitTime(LocalDateTime visitTime) { this.visitTime = visitTime; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public Boolean getRecurring() { return isRecurring; }
    public void setRecurring(Boolean recurring) { isRecurring = recurring; }

    public Frequency getFrequency() { return frequency; }
    public void setFrequency(Frequency frequency) { this.frequency = frequency; }

    public Boolean getNotified() { return notified; }
    public void setNotified(Boolean notified) { this.notified = notified; }
}

enum Frequency {
    ONE_TIME, WEEKLY, MONTHLY, ANNUALLY
}
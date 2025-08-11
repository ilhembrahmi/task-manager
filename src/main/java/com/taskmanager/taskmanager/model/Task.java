package com.taskmanager.taskmanager.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;

    public Task(String title) {
        this.title = title;
    }



     public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {  // ✅ getter
        return title;
    }

    public void setTitle(String title) {  // ✅ setter
        this.title = title;
    }
}

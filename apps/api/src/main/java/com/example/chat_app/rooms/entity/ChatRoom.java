package com.example.chat_app.rooms.entity;

import com.example.chat_app.users.entity.User;
import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "chat_rooms")
@Getter
public class ChatRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "creator_id", nullable = false)
    private User creator;

    protected ChatRoom() {
        // JPA uses this constructor when loading a room.
    }

    public ChatRoom(String name, User creator) {
        this.name = name;
        this.creator = creator;
    }
}
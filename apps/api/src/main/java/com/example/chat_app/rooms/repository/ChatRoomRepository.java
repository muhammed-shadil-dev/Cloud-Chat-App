package com.example.chat_app.rooms.repository;

import com.example.chat_app.rooms.entity.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    List<ChatRoom> findAllByCreator_UsernameOrderByIdDesc(String username);
}
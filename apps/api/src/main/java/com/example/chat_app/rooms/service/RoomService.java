package com.example.chat_app.rooms.service;

import com.example.chat_app.rooms.dto.RoomResponse;
import com.example.chat_app.rooms.entity.ChatRoom;
import com.example.chat_app.rooms.repository.ChatRoomRepository;
import com.example.chat_app.users.entity.User;
import com.example.chat_app.users.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class RoomService {

    private final ChatRoomRepository roomRepository;
    private final UserRepository userRepository;

    public RoomService(ChatRoomRepository roomRepository,
                       UserRepository userRepository) {
        this.roomRepository = roomRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public RoomResponse createRoom(String name, String username) {
        User creator = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User account no longer exists"));

        ChatRoom room = roomRepository.save(new ChatRoom(name.strip(), creator));

        return new RoomResponse(room.getId(), room.getName(), creator.getUsername());
    }
    @Transactional(readOnly = true)
    public List<RoomResponse> listMyRooms(String username) {
        return roomRepository.findAllByCreator_UsernameOrderByIdDesc(username)
                .stream()
                .map(room -> new RoomResponse(room.getId(), room.getName(), username))
                .toList();
    }
}
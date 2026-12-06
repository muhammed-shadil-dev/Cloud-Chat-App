package com.example.chat_app.rooms.controller;

import com.example.chat_app.rooms.dto.CreateRoomRequest;
import com.example.chat_app.rooms.dto.RoomResponse;
import com.example.chat_app.rooms.service.RoomService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoomResponse createRoom(@Valid @RequestBody CreateRoomRequest request,
                                   Principal principal) {
        return roomService.createRoom(request.name(), principal.getName());
    }

    @GetMapping
    public List<RoomResponse> listMyRooms(Principal principal) {
        return roomService.listMyRooms(principal.getName());
    }
}
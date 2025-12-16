package org.example.aichat.controller;

import org.example.aichat.model.ChatRoom;
import org.example.aichat.service.ChatService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
public class ChatController {

    @Resource
    private ChatService chatService;

    /**
     * 用户与AI聊天 - 简化版本
     */
    @PostMapping("/{roomId}/chat")
    public String doChat(@PathVariable("roomId") long roomId,
                         @RequestParam("userPrompt") String userPrompt) {
        String result = chatService.doChat(roomId, userPrompt);
        System.out.println("Controller return = [" + result + "]");
        return result;
    }

    /**
     * 获取聊天室列表 - 简化版本
     */
    @GetMapping("/rooms")
    public List<ChatRoom> getChatRoomList() {
        return chatService.getChatRooms();
    }
}

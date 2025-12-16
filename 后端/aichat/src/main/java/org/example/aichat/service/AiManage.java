package org.example.aichat.service;

import com.volcengine.ark.runtime.model.bot.completion.chat.BotChatCompletionRequest;
import com.volcengine.ark.runtime.model.bot.completion.chat.BotChatCompletionResult;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import com.volcengine.ark.runtime.service.ArkService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class AiManage {

    @Resource
    private ArkService arkService;

    public String doChat(String systemPrompt,String userPrompt){
        final List<ChatMessage> messages = new ArrayList<>();
        final ChatMessage systemMessage = ChatMessage.builder().role(ChatMessageRole.SYSTEM).content(systemPrompt).build();
        final ChatMessage userMessage = ChatMessage.builder().role(ChatMessageRole.USER).content(userPrompt).build();
        messages.add(systemMessage);
        messages.add(userMessage);

        return doChat(messages);

//        BotChatCompletionRequest chatCompletionRequest = BotChatCompletionRequest.builder()
//                .botId("bot-20251211143830-7278g")
//                .messages(messages)
//                .build();
//
//        BotChatCompletionResult chatCompletionResult =  arkService.createBotChatCompletion(chatCompletionRequest);
//        chatCompletionResult.getChoices().forEach(choice -> System.out.println(choice.getMessage().getContent()));
//
//        arkService.shutdownExecutor();
//
//        // the references example
//        if (chatCompletionResult.getReferences() != null) {
//            return (String)chatCompletionResult.getChoices().get(0).getMessage().getContent();
////            chatCompletionResult.getReferences().forEach(ref -> System.out.println(ref.getUrl()));
//        }
//
//        return "no answer";
    }

    public String doChat(List<ChatMessage> messages) {

        BotChatCompletionRequest request = BotChatCompletionRequest.builder()
                .botId("bot-20251211143830-7278g")
                .messages(messages)
                .build();

        BotChatCompletionResult result =
                arkService.createBotChatCompletion(request);

        arkService.shutdownExecutor();

        if (result == null
                || result.getChoices() == null
                || result.getChoices().isEmpty()) {
            return "no answer";
        }

        ChatMessage message = result.getChoices().get(0).getMessage();
        if (message == null || message.getContent() == null) {
            return "no answer";
        }

        return (String) message.getContent();
    }
}

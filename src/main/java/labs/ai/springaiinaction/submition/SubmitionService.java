package labs.ai.springaiinaction.submition;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SubmitionService implements Submition{

    private final ChatClient chatClient;

    public SubmitionService(ChatClient.Builder chatClientBuilder){
        chatClient = chatClientBuilder.build();
    }

    @Override
    public Answer askQuestion(Question question) {
        var answerText = chatClient.prompt()
                .user(question.question())
                .call()
                .content();
        return new Answer(answerText);
    }
}

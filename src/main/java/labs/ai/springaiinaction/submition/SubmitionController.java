package labs.ai.springaiinaction.submition;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submition")
public class SubmitionController {

    private final SubmitionService submitionService;

    public SubmitionController(SubmitionService submitionService){
        this.submitionService = submitionService;
    }

    @PostMapping("/ask")
    public Answer ask(@RequestBody Question question){
        return submitionService.askQuestion(question);
    }
}

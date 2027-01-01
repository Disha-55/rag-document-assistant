package com.ragproject.RAGproject.RagController;
import com.ragproject.RAGproject.RagDTos.AskRequest;
import com.ragproject.RAGproject.RagDTos.AskResponse;
import com.ragproject.RAGproject.RagService.RAgService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/rag")
public class Ragcotroller {
    public Ragcotroller(RAgService ragsericve){
         this.ragsericve=ragsericve;
    }
    private final RAgService ragsericve;

@PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) {
        return "Chunks stored: " + ragsericve.upload(file);
    }

    @PostMapping("/ask")
    public AskResponse ask(@RequestBody AskRequest request) {
        return new AskResponse(ragsericve.ask(request.question()));
    }



}

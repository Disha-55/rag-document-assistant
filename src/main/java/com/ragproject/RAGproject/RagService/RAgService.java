package com.ragproject.RAGproject.RagService;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
@Service
public class RAgService {
    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    public RAgService(VectorStore vectorStore, ChatClient.Builder builder) {
        this.vectorStore = vectorStore;
        this.chatClient = builder
                .defaultSystem("Answer only from the provided context. If it isn't there, say you don't know.")
                .defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .build();
    }

    public int upload(MultipartFile file) {
        var splitter = TokenTextSplitter.builder().build();
        var documents = new PagePdfDocumentReader(file.getResource()).get();
        var chunks = splitter.apply(documents);
        vectorStore.add(chunks);
        return chunks.size();
    }

    public String ask(String question) {
        return chatClient.prompt().user(question).call().content();
    }
}

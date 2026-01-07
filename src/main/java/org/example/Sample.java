package org.example;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.azure.ai.inference.ChatCompletionsClient;
import com.azure.ai.inference.ChatCompletionsClientBuilder;
import com.azure.ai.inference.models.*;
import com.azure.core.credential.AzureKeyCredential;
import com.azure.core.util.Configuration;

public final class Sample {
    /**
     * @param args Unused. Arguments to the program.
     */
    public static void main(String[] args) {
        String key = Configuration.getGlobalConfiguration().get("GITHUB_TOKEN");
        String endpoint = "https://models.github.ai/inference";
        String model = "openai/gpt-4o";

        ChatCompletionsClient client = new ChatCompletionsClientBuilder()
                .credential(new AzureKeyCredential("Bearer "+key))
                .endpoint(endpoint)
                .buildClient();
//
//        List<ChatRequestMessage> chatMessages = Arrays.asList(
//                new ChatRequestSystemMessage("You are a helpful assistant."),
//                new ChatRequestUserMessage("Tell me 3 jokes about trains")
//        );
//
//        ChatCompletionsOptions chatCompletionsOptions = new ChatCompletionsOptions(chatMessages);
//        chatCompletionsOptions.setModel(model);
//        ChatCompletions completions = client.complete(chatCompletionsOptions);
//
//        System.out.printf("%s.%n", completions.getChoice().getMessage().getContent());

        Path testFilePath = Paths.get("blackandredcoat.jpg");
        List<ChatMessageContentItem> contentItems = new ArrayList<>();
        contentItems.add(new ChatMessageTextContentItem("Describe the garment in the photo using fewer than 10 words."));
        contentItems.add(new ChatMessageTextContentItem("Which of the following categories does the garment fall  in? Respond with only a list of the names of the matching categories. Underwear, Top, Bottom, Dress, Shoe, Accessory, Outerwear."));
        contentItems.add(new ChatMessageTextContentItem("What colors is the garment? Respond with only a list of colors."));
        contentItems.add(new ChatMessageTextContentItem("What kind of weather would the garment be good for? Respond with only a list of the names of matching weather types from this list: Rainy, Warm, Hot, Cold, Chilly, Windy."));
//        contentItems.add(new ChatMessageTextContentItem("Identify the garment in the photo. Is it a top, bottom, accessory, or something else? What kind of weather would it be good for? What is its main color, and what are its accents? Any patterns?"));
        contentItems.add(new ChatMessageImageContentItem(testFilePath, "<image-format>"));

        List<ChatRequestMessage> chatMessages = new ArrayList<>();
        chatMessages.add(new ChatRequestSystemMessage("You are a helpful assistant."));
        chatMessages.add(ChatRequestUserMessage.fromContentItems(contentItems));

        ChatCompletionsOptions chatCompletionsOptions = new ChatCompletionsOptions(chatMessages);
        chatCompletionsOptions.setModel(model);

        ChatCompletions completions = client.complete(chatCompletionsOptions);

        System.out.println(completions.getChoice().getMessage().getContent());
    }
}
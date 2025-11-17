import io.github.ollama4j.Ollama;
import io.github.ollama4j.exceptions.OllamaException;
import io.github.ollama4j.models.generate.OllamaGenerateRequest;
import io.github.ollama4j.models.response.Model;
import io.github.ollama4j.models.response.OllamaResult;

import java.util.ArrayList;
import java.util.List;


public class main {
    public static void main(String[] args) throws OllamaException {
        Ollama ollama = new Ollama();
        ollama.setRequestTimeoutSeconds(90); // Set timeout to 60 seconds

        boolean isOllamaServerReachable = ollama.ping();

        System.out.println("Is Ollama server running: " + isOllamaServerReachable);

        List<Model> models = ollama.listModels();

        models.forEach(model -> System.out.println(model.getName()));
        ArrayList<String>names = new ArrayList<>();
        names.add("Name");
        names.add("ABC");
        names.add("DEF");
        names.add("StepUp");
        names.add("AndLearn");
        names.add("samplename");
//        jdfhrgh

       String propmt = "given the following data, give me names with less than 5 characters, Data - " + String.join(", ", names);


        String model = "gemma3:1b";

        OllamaResult result =
                ollama.generate(
                        OllamaGenerateRequest.builder()
                                .withModel(model)
                                .withPrompt(propmt)
                                .build(),
                        null);

        System.out.println(result.getResponse());

    }
}

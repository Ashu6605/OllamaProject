package org.example;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;


public class Main {

    public static void main(String[] args)throws Exception {
        // The client gets the API key from the environment variable GEMINI_API_KEY.
        Client client = Client.builder().apiKey("AIzaSyBF2IFQ0oBqGlewmzdgOkseyBkSgFGVDJ4").build();

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        "Give me the top five bowlers based on wickets in  vinternational cricket history!!!!!",
                        null);

        System.out.println(response.text());
    }
}
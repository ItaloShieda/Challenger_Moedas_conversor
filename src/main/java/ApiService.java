import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class ApiService {

    public ApiResponse getRates(String apiKey, String baseCurrency) throws IOException, InterruptedException {


        String url = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + baseCurrency;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());


        if (response.statusCode() != 200) {
            throw new IOException("Erro na chamada da API: Código " + response.statusCode());
        }

        String jsonBody = response.body();


        Gson gson = new Gson();
        ApiResponse apiResponse = gson.fromJson(jsonBody, ApiResponse.class);

        return apiResponse;
    }
}
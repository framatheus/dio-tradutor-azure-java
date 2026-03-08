import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

public class TradutorArtigos{
    private static final String AZURE_KEY = "INSIRA A CHAVE DO AZURE AQUI";
    private static final String AZURE_REGION = "INSIRA SUA REGIÃO AQUI";
    private static final String AZURE_ENDPOINT = "https://api.cognitive.microsofttranslator.com/translate?api-version=3.0&to=pt";

    public static void main (String[] args) {
        try {
            String textoOriginal = Files.readString(Path.of("artigo-tecnico.txt"));
            System.out.println("Lendo o arquivo\n\n:");

            String jsonInput = "[{\"Text\": \"" + textoOriginal.replace("\n"," ").replace("\"","\\\"") + "\"}]";
            
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(AZURE_ENDPOINT))
                        .header("Content-Type", "application/json")
                        .header("Ocp-Apim-Subscription-Key", AZURE_KEY)
                        .header("Ocp-Apim-Subscription-Region", AZURE_REGION)
                        .POST(HttpRequest.BodyPublishers.ofString(jsonInput))
                        .build();
        HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            String body = response.body();
            String textoTraduzido = body.split("\"text\":\"") [1].split("\"")[0];

            System.out.println("Tradução concluída com sucesso:\n");
            System.out.println(textoTraduzido);
        }   else {
            System.out.println("Erro na API do Azure: Código " + response.statusCode());
            System.out.println(response.body());
        }
        } catch (Exception e) {
            System.out.println("Ocorreu um erro na execução do script: ");
            e.printStackTrace();
        }
    }
}
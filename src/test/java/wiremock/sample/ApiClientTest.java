package wiremock.sample;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

public class ApiClientTest {

    private WireMockServer wireMockServer;
    private ApiClient apiClient;

    @BeforeEach
    public void setup() {
        wireMockServer = new WireMockServer(8089);
        wireMockServer.start();
        configureFor("localhost", 8089);
        apiClient = new ApiClient("http://localhost:8089");
    }

    @AfterEach
    public void teardown() {
        wireMockServer.stop();
    }

    @Test
    public void testGetSampleData() throws IOException {
        stubFor(get(urlEqualTo("/api/sample"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\": \"Hello from WireMock!\"}")));

        String response = apiClient.getSampleData();
        assertEquals("{\"message\": \"Hello from WireMock!\"}", response);

        verify(getRequestedFor(urlEqualTo("/api/sample")));
    }

    @Test
    public void testPostSampleData() throws IOException {
        String requestBody = "{\"name\": \"John Doe\"}";
        String responseBody = "{\"id\": 1, \"status\": \"Created\"}";

        stubFor(post(urlEqualTo("/api/sample"))
                .withRequestBody(equalToJson(requestBody))
                .willReturn(aResponse()
                        .withStatus(201)
                        .withHeader("Content-Type", "application/json")
                        .withBody(responseBody)));

        String response = apiClient.postSampleData(requestBody);
        assertEquals(responseBody, response);

        verify(postRequestedFor(urlEqualTo("/api/sample"))
                .withRequestBody(equalToJson(requestBody)));
    }

    @Test
    public void testPutSampleData() throws IOException {
        String requestBody = "{\"name\": \"John Updated\"}";
        String responseBody = "{\"id\": 1, \"status\": \"Updated\"}";

        stubFor(put(urlEqualTo("/api/sample"))
                .withRequestBody(equalToJson(requestBody))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody(responseBody)));

        String response = apiClient.putSampleData(requestBody);
        assertEquals(responseBody, response);

        verify(putRequestedFor(urlEqualTo("/api/sample"))
                .withRequestBody(equalToJson(requestBody)));
    }

    @Test
    public void testPatchSampleData() throws IOException {
        String requestBody = "{\"name\": \"John Patched\"}";
        String responseBody = "{\"id\": 1, \"status\": \"Patched\"}";

        stubFor(patch(urlEqualTo("/api/sample"))
                .withRequestBody(equalToJson(requestBody))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody(responseBody)));

        String response = apiClient.patchSampleData(requestBody);
        assertEquals(responseBody, response);

        verify(patchRequestedFor(urlEqualTo("/api/sample"))
                .withRequestBody(equalToJson(requestBody)));
    }
}

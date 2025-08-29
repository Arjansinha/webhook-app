package com.example.webhookapp.service;

import com.example.webhookapp.dto.WebhookRequest;
import com.example.webhookapp.dto.WebhookResponse;
import com.example.webhookapp.dto.SolutionRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

  private static final Logger log = LoggerFactory.getLogger(WebhookService.class);

  @Value("${app.webhook.generate-url}")
  private String generateWebhookUrl;

  @Value("${app.webhook.submit-url}")
  private String submitWebhookUrl;

  @Value("${app.user.name}")
  private String userName;

  @Value("${app.user.regNo}")
  private String userRegNo;

  @Value("${app.user.email}")
  private String userEmail;

  @Autowired
  private RestTemplate restTemplate;

  public WebhookResponse generateWebhook() {
    try {
      WebhookRequest request = new WebhookRequest(userName, userRegNo, userEmail);

      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);

      HttpEntity<WebhookRequest> entity = new HttpEntity<>(request, headers);

      log.info("Sending POST request to: {}", generateWebhookUrl);
      ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(
          generateWebhookUrl, entity, WebhookResponse.class);

      WebhookResponse webhookResponse = response.getBody();

      if (webhookResponse != null) {
        log.info("Webhook generated successfully!");
        return webhookResponse;
      } else {
        throw new RuntimeException("Received null response");
      }

    } catch (Exception e) {
      log.error("Error generating webhook: ", e);
      throw new RuntimeException("Failed to generate webhook", e);
    }
  }

  public void submitSolution(String finalQuery, String accessToken) {
    try {
      SolutionRequest request = new SolutionRequest(finalQuery);

      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      headers.setBearerAuth(accessToken);

      HttpEntity<SolutionRequest> entity = new HttpEntity<>(request, headers);

      log.info("Submitting solution...");
      ResponseEntity<String> response = restTemplate.postForEntity(
          submitWebhookUrl, entity, String.class);

      log.info("Solution submitted successfully! Status: {}", response.getStatusCode());

    } catch (Exception e) {
      log.error("Error submitting solution: ", e);
      throw new RuntimeException("Failed to submit solution", e);
    }
  }
}
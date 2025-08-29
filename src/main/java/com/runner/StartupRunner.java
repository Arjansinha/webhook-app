package com.example.webhookapp.runner;

import com.example.webhookapp.dto.WebhookResponse;
import com.example.webhookapp.service.SqlProblemSolver;
import com.example.webhookapp.service.WebhookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements ApplicationRunner {

  private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

  @Autowired
  private WebhookService webhookService;

  @Autowired
  private SqlProblemSolver sqlProblemSolver;

  @Value("${app.user.regNo}")
  private String userRegNo;

  @Override
  public void run(ApplicationArguments args) throws Exception {
    log.info("=== Starting Webhook Application Workflow ===");

    try {
      // Step 1: Generate webhook
      log.info("Step 1: Generating webhook...");
      WebhookResponse webhookResponse = webhookService.generateWebhook();

      // Step 2: Solve SQL problem
      log.info("Step 2: Solving SQL problem...");
      String sqlSolution = sqlProblemSolver.solveProblem(userRegNo);

      // Step 3: Submit solution
      log.info("Step 3: Submitting solution...");
      webhookService.submitSolution(sqlSolution, webhookResponse.getAccessToken());

      log.info("=== Workflow Completed Successfully! ===");

    } catch (Exception e) {
      log.error("=== Workflow Failed ===", e);
      System.exit(1);
    }
  }
}
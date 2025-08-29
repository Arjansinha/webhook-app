package com.example.webhookapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SqlProblemSolver {

  private static final Logger log = LoggerFactory.getLogger(SqlProblemSolver.class);

  public String solveProblem(String regNo) {
    String lastTwoDigits = regNo.substring(Math.max(0, regNo.length() - 2));
    int lastTwoDigitsInt = Integer.parseInt(lastTwoDigits);
    boolean isOdd = lastTwoDigitsInt % 2 == 1;

    log.info("RegNo: {}, Last digits: {}, Is odd: {}", regNo, lastTwoDigits, isOdd);

    if (isOdd) {
      return solveQuestion1();
    } else {
      return solveQuestion2();
    }
  }

  private String solveQuestion1() {
    log.info("Solving Question 1 (Odd registration number)");

    // SQL Solution for Question 1
    String sqlQuery = "SELECT " +
        "p.AMOUNT AS SALARY, " +
        "CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, " +
        "FLOOR(DATEDIFF(CURDATE(), e.DOB) / 365.25) AS AGE, " +
        "d.DEPARTMENT_NAME " +
        "FROM PAYMENTS p " +
        "INNER JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID " +
        "INNER JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
        "WHERE DAY(p.PAYMENT_TIME) != 1 " +
        "ORDER BY p.AMOUNT DESC " +
        "LIMIT 1";

    log.info("Question 1 SQL Solution: {}", sqlQuery);
    return sqlQuery;
  }

  private String solveQuestion2() {
    log.info("Solving Question 2 (Even registration number)");

    // TODO: Implement Question 2 solution when you get that document
    String sqlQuery = "SELECT * FROM example_table WHERE condition = 'value'";

    log.info("Question 2 SQL Solution: {}", sqlQuery);
    return sqlQuery;
  }
}
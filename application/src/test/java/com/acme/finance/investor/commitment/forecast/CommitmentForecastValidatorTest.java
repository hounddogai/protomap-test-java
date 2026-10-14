package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CommitmentForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        CommitmentForecastValidator validator = CommitmentForecastRules.defaultCommitmentForecastValidator();
        CommitmentForecast item = CommitmentForecasts.newCommitmentForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

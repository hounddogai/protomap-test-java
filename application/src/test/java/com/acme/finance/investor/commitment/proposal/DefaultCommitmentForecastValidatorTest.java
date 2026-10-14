package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultCommitmentForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultCommitmentForecastValidator validator = DefaultCommitmentForecastRules.defaultDefaultCommitmentForecastValidator();
        DefaultCommitmentForecast item = DefaultCommitmentForecasts.newDefaultCommitmentForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

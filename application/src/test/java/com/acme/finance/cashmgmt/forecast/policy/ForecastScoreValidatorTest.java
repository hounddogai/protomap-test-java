package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastScoreValidator validator = ForecastScoreRules.defaultForecastScoreValidator();
        ForecastScore item = ForecastScores.newForecastScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

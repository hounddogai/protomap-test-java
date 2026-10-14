package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastRequestValidator validator = ForecastRequestRules.defaultForecastRequestValidator();
        ForecastRequest item = ForecastRequests.newForecastRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

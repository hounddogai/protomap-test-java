package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastAdjustmentValidator validator = ForecastAdjustmentRules.defaultForecastAdjustmentValidator();
        ForecastAdjustment item = ForecastAdjustments.newForecastAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

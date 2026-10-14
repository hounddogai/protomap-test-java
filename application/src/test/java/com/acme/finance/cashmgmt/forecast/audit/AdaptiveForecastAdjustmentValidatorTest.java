package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveForecastAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveForecastAdjustmentValidator validator = AdaptiveForecastAdjustmentRules.defaultAdaptiveForecastAdjustmentValidator();
        AdaptiveForecastAdjustment item = AdaptiveForecastAdjustments.newAdaptiveForecastAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

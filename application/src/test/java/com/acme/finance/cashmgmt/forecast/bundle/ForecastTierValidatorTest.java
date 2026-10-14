package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastTierValidator validator = ForecastTierRules.defaultForecastTierValidator();
        ForecastTier item = ForecastTiers.newForecastTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

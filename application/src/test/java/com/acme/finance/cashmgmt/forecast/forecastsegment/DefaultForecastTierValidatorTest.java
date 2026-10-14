package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultForecastTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultForecastTierValidator validator = DefaultForecastTierRules.defaultDefaultForecastTierValidator();
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

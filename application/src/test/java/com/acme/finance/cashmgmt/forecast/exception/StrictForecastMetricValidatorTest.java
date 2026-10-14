package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictForecastMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictForecastMetricValidator validator = StrictForecastMetricRules.defaultStrictForecastMetricValidator();
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalForecastMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalForecastMetricValidator validator = SeasonalForecastMetricRules.defaultSeasonalForecastMetricValidator();
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalPoolMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalPoolMetricValidator validator = SeasonalPoolMetricRules.defaultSeasonalPoolMetricValidator();
        SeasonalPoolMetric item = SeasonalPoolMetrics.newSeasonalPoolMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

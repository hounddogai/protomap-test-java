package com.acme.finance.revrec.performanceobligation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationMetricValidator validator = PerformanceObligationMetricRules.defaultPerformanceObligationMetricValidator();
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

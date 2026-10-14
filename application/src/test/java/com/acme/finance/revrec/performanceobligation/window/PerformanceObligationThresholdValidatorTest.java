package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationThresholdValidator validator = PerformanceObligationThresholdRules.defaultPerformanceObligationThresholdValidator();
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

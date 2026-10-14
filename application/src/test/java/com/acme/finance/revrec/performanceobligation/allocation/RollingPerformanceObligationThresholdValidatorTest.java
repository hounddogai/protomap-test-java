package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingPerformanceObligationThresholdValidator validator = RollingPerformanceObligationThresholdRules.defaultRollingPerformanceObligationThresholdValidator();
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

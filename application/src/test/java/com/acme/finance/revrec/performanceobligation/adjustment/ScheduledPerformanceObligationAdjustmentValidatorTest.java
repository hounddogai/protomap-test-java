package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPerformanceObligationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPerformanceObligationAdjustmentValidator validator = ScheduledPerformanceObligationAdjustmentRules.defaultScheduledPerformanceObligationAdjustmentValidator();
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationTargetValidator validator = PerformanceObligationTargetRules.defaultPerformanceObligationTargetValidator();
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

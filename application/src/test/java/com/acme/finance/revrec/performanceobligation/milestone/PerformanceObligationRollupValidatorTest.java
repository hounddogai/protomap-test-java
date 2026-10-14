package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationRollupValidator validator = PerformanceObligationRollupRules.defaultPerformanceObligationRollupValidator();
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

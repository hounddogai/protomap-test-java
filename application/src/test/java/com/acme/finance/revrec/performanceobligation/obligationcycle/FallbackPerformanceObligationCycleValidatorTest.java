package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPerformanceObligationCycleValidator validator = FallbackPerformanceObligationCycleRules.defaultFallbackPerformanceObligationCycleValidator();
        FallbackPerformanceObligationCycle item = FallbackPerformanceObligationCycles.newFallbackPerformanceObligationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

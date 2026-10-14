package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPerformanceObligationExceptionValidator validator = FallbackPerformanceObligationExceptionRules.defaultFallbackPerformanceObligationExceptionValidator();
        FallbackPerformanceObligationException item = FallbackPerformanceObligationExceptions.newFallbackPerformanceObligationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

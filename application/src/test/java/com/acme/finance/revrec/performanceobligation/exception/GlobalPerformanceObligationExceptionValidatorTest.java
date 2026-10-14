package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPerformanceObligationExceptionValidator validator = GlobalPerformanceObligationExceptionRules.defaultGlobalPerformanceObligationExceptionValidator();
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

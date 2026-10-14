package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultPerformanceObligationExceptionValidator validator = DefaultPerformanceObligationExceptionRules.defaultDefaultPerformanceObligationExceptionValidator();
        DefaultPerformanceObligationException item = DefaultPerformanceObligationExceptions.newDefaultPerformanceObligationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

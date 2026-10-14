package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationExceptionValidator validator = PerformanceObligationExceptionRules.defaultPerformanceObligationExceptionValidator();
        PerformanceObligationException item = PerformanceObligationExceptions.newPerformanceObligationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

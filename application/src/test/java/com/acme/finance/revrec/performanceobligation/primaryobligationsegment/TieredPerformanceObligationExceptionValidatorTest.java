package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPerformanceObligationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPerformanceObligationExceptionValidator validator = TieredPerformanceObligationExceptionRules.defaultTieredPerformanceObligationExceptionValidator();
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

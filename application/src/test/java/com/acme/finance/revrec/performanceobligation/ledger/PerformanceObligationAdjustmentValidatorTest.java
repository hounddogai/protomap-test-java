package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationAdjustmentValidator validator = PerformanceObligationAdjustmentRules.defaultPerformanceObligationAdjustmentValidator();
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

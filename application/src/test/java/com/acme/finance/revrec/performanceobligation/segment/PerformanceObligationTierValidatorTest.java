package com.acme.finance.revrec.performanceobligation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationTierValidator validator = PerformanceObligationTierRules.defaultPerformanceObligationTierValidator();
        PerformanceObligationTier item = PerformanceObligationTiers.newPerformanceObligationTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

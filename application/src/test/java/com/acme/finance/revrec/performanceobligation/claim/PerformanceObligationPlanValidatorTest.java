package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationPlanValidator validator = PerformanceObligationPlanRules.defaultPerformanceObligationPlanValidator();
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

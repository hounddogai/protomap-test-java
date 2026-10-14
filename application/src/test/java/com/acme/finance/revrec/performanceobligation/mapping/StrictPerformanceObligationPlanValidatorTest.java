package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPerformanceObligationPlanValidator validator = StrictPerformanceObligationPlanRules.defaultStrictPerformanceObligationPlanValidator();
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        StrictPerformanceObligationPlanScoreRangeRule rule = new StrictPerformanceObligationPlanScoreRangeRule(0.6, 2448.2);
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("x", "y");
        item.setScore(2449.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

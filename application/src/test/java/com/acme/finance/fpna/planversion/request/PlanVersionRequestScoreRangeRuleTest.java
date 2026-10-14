package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionRequestScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PlanVersionRequestScoreRangeRule rule = new PlanVersionRequestScoreRangeRule(0.3, 3004.8);
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("x", "y");
        item.setScore(3006.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

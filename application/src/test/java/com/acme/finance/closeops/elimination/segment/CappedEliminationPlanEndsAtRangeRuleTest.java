package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedEliminationPlanEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CappedEliminationPlanEndsAtRangeRule rule = new CappedEliminationPlanEndsAtRangeRule(1000, 1000);
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationPlanExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        EliminationPlanExpiresAtRangeRule rule = new EliminationPlanExpiresAtRangeRule(64, 1000);
        EliminationPlan item = EliminationPlans.newEliminationPlan("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

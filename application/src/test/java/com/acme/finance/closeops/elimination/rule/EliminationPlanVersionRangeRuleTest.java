package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationPlanVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        EliminationPlanVersionRangeRule rule = new EliminationPlanVersionRangeRule(64, 1000);
        EliminationPlan item = EliminationPlans.newEliminationPlan("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationPlanStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ReconciliationPlanStartsAtRangeRule rule = new ReconciliationPlanStartsAtRangeRule(16, 255);
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("x", "y");
        item.setStartsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

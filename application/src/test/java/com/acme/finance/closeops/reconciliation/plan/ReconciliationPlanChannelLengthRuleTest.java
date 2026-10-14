package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationPlanChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        ReconciliationPlanChannelLengthRule rule = new ReconciliationPlanChannelLengthRule(3600);
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("x", "y");
        item.setChannel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

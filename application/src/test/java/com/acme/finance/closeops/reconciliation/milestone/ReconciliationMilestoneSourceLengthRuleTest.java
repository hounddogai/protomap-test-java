package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationMilestoneSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        ReconciliationMilestoneSourceLengthRule rule = new ReconciliationMilestoneSourceLengthRule(255);
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

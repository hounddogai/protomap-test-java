package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduledReconciliationRequestLabelLengthRule rule = new ScheduledReconciliationRequestLabelLengthRule(32);
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

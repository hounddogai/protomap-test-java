package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledReconciliationRequestCodeLengthRule rule = new ScheduledReconciliationRequestCodeLengthRule(86400);
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

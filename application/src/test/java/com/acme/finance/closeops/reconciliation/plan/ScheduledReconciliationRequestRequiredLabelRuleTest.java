package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledReconciliationRequestRequiredLabelRule rule = new ScheduledReconciliationRequestRequiredLabelRule("scheduled reconciliation request needs an entry");
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

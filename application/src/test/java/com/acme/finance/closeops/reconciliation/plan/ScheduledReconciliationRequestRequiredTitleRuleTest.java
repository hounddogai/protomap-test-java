package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledReconciliationRequestRequiredTitleRule rule = new ScheduledReconciliationRequestRequiredTitleRule("scheduled reconciliation request needs this field");
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

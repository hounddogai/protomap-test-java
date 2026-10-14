package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationAssignmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        ReconciliationAssignmentSummaryLengthRule rule = new ReconciliationAssignmentSummaryLengthRule(80);
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("x", "y");
        item.setSummary("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

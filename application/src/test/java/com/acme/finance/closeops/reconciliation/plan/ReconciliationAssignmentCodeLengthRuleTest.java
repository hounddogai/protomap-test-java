package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReconciliationAssignmentCodeLengthRule rule = new ReconciliationAssignmentCodeLengthRule(120);
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

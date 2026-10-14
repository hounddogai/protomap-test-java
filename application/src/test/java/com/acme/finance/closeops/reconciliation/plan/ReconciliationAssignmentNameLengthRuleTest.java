package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReconciliationAssignmentNameLengthRule rule = new ReconciliationAssignmentNameLengthRule(120);
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

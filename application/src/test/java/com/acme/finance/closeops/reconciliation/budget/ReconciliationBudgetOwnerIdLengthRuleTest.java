package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationBudgetOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ReconciliationBudgetOwnerIdLengthRule rule = new ReconciliationBudgetOwnerIdLengthRule(32);
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("x", "y");
        item.setOwnerId("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

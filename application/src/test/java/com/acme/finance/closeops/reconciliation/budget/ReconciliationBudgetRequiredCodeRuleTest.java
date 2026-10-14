package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReconciliationBudgetRequiredCodeRule rule = new ReconciliationBudgetRequiredCodeRule("reconciliation budget needs an entry");
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

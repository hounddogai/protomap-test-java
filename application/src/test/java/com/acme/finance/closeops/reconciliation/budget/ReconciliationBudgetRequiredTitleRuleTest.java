package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReconciliationBudgetRequiredTitleRule rule = new ReconciliationBudgetRequiredTitleRule("reconciliation budget needs this field");
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

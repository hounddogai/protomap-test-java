package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBudgetRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ReconciliationBudgetRevisionRangeRule rule = new ReconciliationBudgetRevisionRangeRule(1000, 86400);
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

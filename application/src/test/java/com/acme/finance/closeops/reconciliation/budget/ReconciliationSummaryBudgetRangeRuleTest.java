package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSummaryBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ReconciliationSummaryBudgetRangeRule rule = new ReconciliationSummaryBudgetRangeRule(5.3, 4319.9);
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("x", "y");
        item.setBudget(4321.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

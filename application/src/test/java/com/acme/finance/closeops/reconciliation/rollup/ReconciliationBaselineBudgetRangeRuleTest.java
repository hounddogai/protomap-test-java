package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBaselineBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ReconciliationBaselineBudgetRangeRule rule = new ReconciliationBaselineBudgetRangeRule(4.3, 2973.8);
        ReconciliationBaseline item = ReconciliationBaselines.newReconciliationBaseline("x", "y");
        item.setBudget(2975.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

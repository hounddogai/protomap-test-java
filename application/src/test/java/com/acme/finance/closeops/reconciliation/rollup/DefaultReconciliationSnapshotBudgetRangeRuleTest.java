package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReconciliationSnapshotBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        DefaultReconciliationSnapshotBudgetRangeRule rule = new DefaultReconciliationSnapshotBudgetRangeRule(8.5, 3851.2);
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("x", "y");
        item.setBudget(3852.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationVariancePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        ReconciliationVariancePriorityRangeRule rule = new ReconciliationVariancePriorityRangeRule(255, 1000);
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

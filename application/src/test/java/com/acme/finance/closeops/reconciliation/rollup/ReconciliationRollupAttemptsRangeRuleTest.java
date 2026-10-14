package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationRollupAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ReconciliationRollupAttemptsRangeRule rule = new ReconciliationRollupAttemptsRangeRule(16, 32);
        ReconciliationRollup item = ReconciliationRollups.newReconciliationRollup("x", "y");
        item.setAttempts(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

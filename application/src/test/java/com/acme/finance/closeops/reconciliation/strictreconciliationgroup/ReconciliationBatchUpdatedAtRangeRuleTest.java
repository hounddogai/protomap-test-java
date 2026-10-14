package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBatchUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ReconciliationBatchUpdatedAtRangeRule rule = new ReconciliationBatchUpdatedAtRangeRule(80, 255);
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

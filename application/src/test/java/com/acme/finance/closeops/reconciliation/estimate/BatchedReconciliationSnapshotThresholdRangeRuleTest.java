package com.acme.finance.closeops.reconciliation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationSnapshotThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        BatchedReconciliationSnapshotThresholdRangeRule rule = new BatchedReconciliationSnapshotThresholdRangeRule(0.1, 3837.8);
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("x", "y");
        item.setThreshold(3839.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

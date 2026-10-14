package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        BatchedConsolidationSnapshotCapacityRangeRule rule = new BatchedConsolidationSnapshotCapacityRangeRule(80, 3600);
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

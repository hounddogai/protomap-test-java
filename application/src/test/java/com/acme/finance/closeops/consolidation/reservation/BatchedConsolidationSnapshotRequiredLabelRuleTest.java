package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedConsolidationSnapshotRequiredLabelRule rule = new BatchedConsolidationSnapshotRequiredLabelRule("batched consolidation snapshot needs a value");
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

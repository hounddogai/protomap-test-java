package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        BatchedConsolidationSnapshotRequiredSourceRule rule = new BatchedConsolidationSnapshotRequiredSourceRule("batched consolidation snapshot needs this field");
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

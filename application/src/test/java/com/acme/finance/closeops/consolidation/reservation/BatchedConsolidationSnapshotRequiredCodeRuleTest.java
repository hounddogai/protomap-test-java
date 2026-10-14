package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedConsolidationSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedConsolidationSnapshotRequiredCodeRule rule = new BatchedConsolidationSnapshotRequiredCodeRule("batched consolidation snapshot needs this field");
        BatchedConsolidationSnapshot item = BatchedConsolidationSnapshots.newBatchedConsolidationSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

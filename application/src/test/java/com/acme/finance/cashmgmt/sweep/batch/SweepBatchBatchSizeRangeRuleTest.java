package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepBatchBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        SweepBatchBatchSizeRangeRule rule = new SweepBatchBatchSizeRangeRule(120, 255);
        SweepBatch item = SweepBatches.newSweepBatch("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

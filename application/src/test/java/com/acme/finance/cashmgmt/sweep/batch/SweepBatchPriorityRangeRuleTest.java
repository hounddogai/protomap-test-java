package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepBatchPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        SweepBatchPriorityRangeRule rule = new SweepBatchPriorityRangeRule(255, 1000);
        SweepBatch item = SweepBatches.newSweepBatch("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

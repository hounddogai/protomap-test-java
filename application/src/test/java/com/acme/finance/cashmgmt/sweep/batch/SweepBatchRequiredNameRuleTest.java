package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SweepBatchRequiredNameRule rule = new SweepBatchRequiredNameRule("sweep batch needs a value");
        SweepBatch item = SweepBatches.newSweepBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

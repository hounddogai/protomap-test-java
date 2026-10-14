package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPoolSlotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedPoolSlotRequiredLabelRule rule = new BatchedPoolSlotRequiredLabelRule("batched pool slot needs a value");
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPoolSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedPoolSlotNameLengthRule rule = new BatchedPoolSlotNameLengthRule(255);
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

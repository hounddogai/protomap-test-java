package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedPlanVersionSlotRequiredNameRule rule = new BatchedPlanVersionSlotRequiredNameRule("batched plan version slot needs an entry");
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

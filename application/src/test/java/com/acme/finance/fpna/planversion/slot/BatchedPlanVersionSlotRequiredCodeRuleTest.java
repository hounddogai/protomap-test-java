package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedPlanVersionSlotRequiredCodeRule rule = new BatchedPlanVersionSlotRequiredCodeRule("batched plan version slot needs this field");
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

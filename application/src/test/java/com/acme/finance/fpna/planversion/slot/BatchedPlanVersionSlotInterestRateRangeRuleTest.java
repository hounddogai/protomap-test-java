package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPlanVersionSlotInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        BatchedPlanVersionSlotInterestRateRangeRule rule = new BatchedPlanVersionSlotInterestRateRangeRule(1.0, 4265.8);
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("x", "y");
        item.setInterestRate(4267.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

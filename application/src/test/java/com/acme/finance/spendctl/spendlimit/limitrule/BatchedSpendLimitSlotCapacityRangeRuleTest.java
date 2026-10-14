package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitSlotCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        BatchedSpendLimitSlotCapacityRangeRule rule = new BatchedSpendLimitSlotCapacityRangeRule(120, 255);
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseSlotBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        RightOfUseSlotBatchSizeRangeRule rule = new RightOfUseSlotBatchSizeRangeRule(16, 1000);
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

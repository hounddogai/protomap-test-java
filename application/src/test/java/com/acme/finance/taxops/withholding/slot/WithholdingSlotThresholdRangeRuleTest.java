package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingSlotThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        WithholdingSlotThresholdRangeRule rule = new WithholdingSlotThresholdRangeRule(6.8, 4017.1);
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("x", "y");
        item.setThreshold(4018.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

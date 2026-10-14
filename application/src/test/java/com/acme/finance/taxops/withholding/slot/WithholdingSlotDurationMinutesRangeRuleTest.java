package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingSlotDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        WithholdingSlotDurationMinutesRangeRule rule = new WithholdingSlotDurationMinutesRangeRule(32, 1000);
        WithholdingSlot item = WithholdingSlots.newWithholdingSlot("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

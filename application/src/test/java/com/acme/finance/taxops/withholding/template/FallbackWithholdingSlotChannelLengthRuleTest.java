package com.acme.finance.taxops.withholding.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackWithholdingSlotChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        FallbackWithholdingSlotChannelLengthRule rule = new FallbackWithholdingSlotChannelLengthRule(3600);
        FallbackWithholdingSlot item = FallbackWithholdingSlots.newFallbackWithholdingSlot("x", "y");
        item.setChannel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

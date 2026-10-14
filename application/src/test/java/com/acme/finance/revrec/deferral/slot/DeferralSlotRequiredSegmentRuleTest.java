package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSlotRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        DeferralSlotRequiredSegmentRule rule = new DeferralSlotRequiredSegmentRule("deferral slot needs a value");
        DeferralSlot item = DeferralSlots.newDeferralSlot("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

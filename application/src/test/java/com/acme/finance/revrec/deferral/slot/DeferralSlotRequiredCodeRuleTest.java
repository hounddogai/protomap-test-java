package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralSlotRequiredCodeRule rule = new DeferralSlotRequiredCodeRule("deferral slot needs a value");
        DeferralSlot item = DeferralSlots.newDeferralSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

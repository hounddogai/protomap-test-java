package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralSlotCodeLengthRule rule = new DeferralSlotCodeLengthRule(86400);
        DeferralSlot item = DeferralSlots.newDeferralSlot("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

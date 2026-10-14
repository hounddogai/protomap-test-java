package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAccrualSlotChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        GlobalAccrualSlotChannelLengthRule rule = new GlobalAccrualSlotChannelLengthRule(16);
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("x", "y");
        item.setChannel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAccrualSlotRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        GlobalAccrualSlotRequiredChannelRule rule = new GlobalAccrualSlotRequiredChannelRule("global accrual slot needs an entry");
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

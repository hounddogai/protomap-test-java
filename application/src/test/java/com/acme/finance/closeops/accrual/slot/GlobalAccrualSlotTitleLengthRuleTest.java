package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAccrualSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalAccrualSlotTitleLengthRule rule = new GlobalAccrualSlotTitleLengthRule(3600);
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAccrualSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalAccrualSlotRequiredCodeRule rule = new GlobalAccrualSlotRequiredCodeRule("global accrual slot needs an entry");
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

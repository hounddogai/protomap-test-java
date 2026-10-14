package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAccrualSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalAccrualSlotRequiredTitleRule rule = new GlobalAccrualSlotRequiredTitleRule("global accrual slot needs a value");
        GlobalAccrualSlot item = GlobalAccrualSlots.newGlobalAccrualSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

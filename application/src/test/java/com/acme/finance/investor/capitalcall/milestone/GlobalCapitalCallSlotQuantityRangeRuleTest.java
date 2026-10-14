package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        GlobalCapitalCallSlotQuantityRangeRule rule = new GlobalCapitalCallSlotQuantityRangeRule(16, 255);
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("x", "y");
        item.setQuantity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

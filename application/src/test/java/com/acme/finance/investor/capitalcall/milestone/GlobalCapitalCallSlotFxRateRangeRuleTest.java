package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        GlobalCapitalCallSlotFxRateRangeRule rule = new GlobalCapitalCallSlotFxRateRangeRule(6.5, 2254.5);
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("x", "y");
        item.setFxRate(2256.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

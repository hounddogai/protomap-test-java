package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalCapitalCallSlotRequiredCodeRule rule = new GlobalCapitalCallSlotRequiredCodeRule("global capital call slot needs a value");
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

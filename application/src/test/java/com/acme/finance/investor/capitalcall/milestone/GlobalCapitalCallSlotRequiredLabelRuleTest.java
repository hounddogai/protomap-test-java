package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallSlotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalCapitalCallSlotRequiredLabelRule rule = new GlobalCapitalCallSlotRequiredLabelRule("global capital call slot needs a value");
        GlobalCapitalCallSlot item = GlobalCapitalCallSlots.newGlobalCapitalCallSlot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

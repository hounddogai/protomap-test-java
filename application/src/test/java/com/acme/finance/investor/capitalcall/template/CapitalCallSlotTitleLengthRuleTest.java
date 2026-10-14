package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CapitalCallSlotTitleLengthRule rule = new CapitalCallSlotTitleLengthRule(1000);
        CapitalCallSlot item = CapitalCallSlots.newCapitalCallSlot("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

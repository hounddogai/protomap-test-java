package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallSlotCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallSlotCodeLengthRule rule = new CapitalCallSlotCodeLengthRule(120);
        CapitalCallSlot item = CapitalCallSlots.newCapitalCallSlot("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavSlotCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ScheduledNavSlotCurrencyLengthRule rule = new ScheduledNavSlotCurrencyLengthRule(120);
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

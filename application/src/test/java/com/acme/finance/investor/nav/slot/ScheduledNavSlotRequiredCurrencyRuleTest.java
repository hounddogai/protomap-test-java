package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavSlotRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        ScheduledNavSlotRequiredCurrencyRule rule = new ScheduledNavSlotRequiredCurrencyRule("scheduled nav slot needs an entry");
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

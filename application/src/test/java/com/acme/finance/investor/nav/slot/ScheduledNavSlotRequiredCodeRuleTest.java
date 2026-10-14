package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledNavSlotRequiredCodeRule rule = new ScheduledNavSlotRequiredCodeRule("scheduled nav slot needs this field");
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

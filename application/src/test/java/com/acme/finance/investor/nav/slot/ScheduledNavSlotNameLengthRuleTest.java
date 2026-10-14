package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScheduledNavSlotNameLengthRule rule = new ScheduledNavSlotNameLengthRule(80);
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

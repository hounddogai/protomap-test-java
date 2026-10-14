package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNavSlotRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledNavSlotRequiredLabelRule rule = new ScheduledNavSlotRequiredLabelRule("scheduled nav slot needs a value");
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

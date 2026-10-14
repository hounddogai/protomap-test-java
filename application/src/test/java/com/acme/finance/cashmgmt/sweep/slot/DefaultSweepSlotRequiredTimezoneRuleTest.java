package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultSweepSlotRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        DefaultSweepSlotRequiredTimezoneRule rule = new DefaultSweepSlotRequiredTimezoneRule("default sweep slot needs a value");
        DefaultSweepSlot item = DefaultSweepSlots.newDefaultSweepSlot("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

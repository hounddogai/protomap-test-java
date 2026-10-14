package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepSlotWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        SweepSlotWindowDaysRangeRule rule = new SweepSlotWindowDaysRangeRule(32, 64);
        SweepSlot item = SweepSlots.newSweepSlot("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

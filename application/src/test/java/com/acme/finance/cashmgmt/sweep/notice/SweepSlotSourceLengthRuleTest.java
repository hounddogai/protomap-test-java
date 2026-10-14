package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepSlotSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        SweepSlotSourceLengthRule rule = new SweepSlotSourceLengthRule(32);
        SweepSlot item = SweepSlots.newSweepSlot("x", "y");
        item.setSource("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

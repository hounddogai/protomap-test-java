package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SweepSlotRequiredCodeRule rule = new SweepSlotRequiredCodeRule("sweep slot needs an entry");
        SweepSlot item = SweepSlots.newSweepSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

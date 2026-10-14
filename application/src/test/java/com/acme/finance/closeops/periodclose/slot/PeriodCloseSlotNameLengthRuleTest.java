package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PeriodCloseSlotNameLengthRule rule = new PeriodCloseSlotNameLengthRule(32);
        PeriodCloseSlot item = PeriodCloseSlots.newPeriodCloseSlot("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

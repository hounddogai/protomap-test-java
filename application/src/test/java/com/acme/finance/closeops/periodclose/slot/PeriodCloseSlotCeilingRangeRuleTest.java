package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseSlotCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PeriodCloseSlotCeilingRangeRule rule = new PeriodCloseSlotCeilingRangeRule(1.3, 3585.2);
        PeriodCloseSlot item = PeriodCloseSlots.newPeriodCloseSlot("x", "y");
        item.setCeiling(3586.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

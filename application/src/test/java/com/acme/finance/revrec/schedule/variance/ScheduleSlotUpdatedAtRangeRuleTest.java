package com.acme.finance.revrec.schedule.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSlotUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ScheduleSlotUpdatedAtRangeRule rule = new ScheduleSlotUpdatedAtRangeRule(120, 1000);
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

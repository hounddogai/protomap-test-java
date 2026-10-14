package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleEntryCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ScheduleEntryCreatedAtRangeRule rule = new ScheduleEntryCreatedAtRangeRule(32, 64);
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

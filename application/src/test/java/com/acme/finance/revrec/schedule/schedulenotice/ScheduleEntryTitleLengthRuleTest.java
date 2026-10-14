package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleEntryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduleEntryTitleLengthRule rule = new ScheduleEntryTitleLengthRule(255);
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

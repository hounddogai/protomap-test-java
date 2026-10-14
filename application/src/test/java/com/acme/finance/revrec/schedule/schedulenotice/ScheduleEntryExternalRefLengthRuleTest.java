package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleEntryExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ScheduleEntryExternalRefLengthRule rule = new ScheduleEntryExternalRefLengthRule(86400);
        ScheduleEntry item = ScheduleEntries.newScheduleEntry("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ScheduleWindowNameLengthRule rule = new ScheduleWindowNameLengthRule(16);
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

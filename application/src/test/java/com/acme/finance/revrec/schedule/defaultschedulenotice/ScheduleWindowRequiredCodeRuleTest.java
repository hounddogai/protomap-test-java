package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleWindowRequiredCodeRule rule = new ScheduleWindowRequiredCodeRule("schedule window needs this field");
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

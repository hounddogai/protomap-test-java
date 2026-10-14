package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduleWindowRequiredTitleRule rule = new ScheduleWindowRequiredTitleRule("schedule window needs this field");
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

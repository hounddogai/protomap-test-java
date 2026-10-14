package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleWindowStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ScheduleWindowStartsAtRangeRule rule = new ScheduleWindowStartsAtRangeRule(255, 3600);
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleWindowWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ScheduleWindowWeightRangeRule rule = new ScheduleWindowWeightRangeRule(8.4, 804.4);
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("x", "y");
        item.setWeight(805.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

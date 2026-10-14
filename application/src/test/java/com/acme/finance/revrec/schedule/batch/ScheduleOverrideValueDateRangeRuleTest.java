package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleOverrideValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ScheduleOverrideValueDateRangeRule rule = new ScheduleOverrideValueDateRangeRule(80, 255);
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("x", "y");
        item.setValueDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

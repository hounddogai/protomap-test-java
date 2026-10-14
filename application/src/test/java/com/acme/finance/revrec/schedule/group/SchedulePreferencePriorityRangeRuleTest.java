package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SchedulePreferencePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        SchedulePreferencePriorityRangeRule rule = new SchedulePreferencePriorityRangeRule(3600, 3600);
        SchedulePreference item = SchedulePreferences.newSchedulePreference("x", "y");
        item.setPriority(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

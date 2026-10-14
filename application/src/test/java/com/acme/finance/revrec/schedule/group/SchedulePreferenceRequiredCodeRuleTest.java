package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SchedulePreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SchedulePreferenceRequiredCodeRule rule = new SchedulePreferenceRequiredCodeRule("schedule preference needs an entry");
        SchedulePreference item = SchedulePreferences.newSchedulePreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

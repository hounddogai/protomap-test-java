package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SchedulePreferenceRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        SchedulePreferenceRequiredRegionRule rule = new SchedulePreferenceRequiredRegionRule("schedule preference needs this field");
        SchedulePreference item = SchedulePreferences.newSchedulePreference("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

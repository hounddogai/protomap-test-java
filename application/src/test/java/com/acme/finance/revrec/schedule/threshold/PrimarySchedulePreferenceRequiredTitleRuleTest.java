package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySchedulePreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimarySchedulePreferenceRequiredTitleRule rule = new PrimarySchedulePreferenceRequiredTitleRule("primary schedule preference needs a value");
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

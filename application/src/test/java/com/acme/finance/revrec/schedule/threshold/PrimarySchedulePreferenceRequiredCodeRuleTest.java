package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySchedulePreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimarySchedulePreferenceRequiredCodeRule rule = new PrimarySchedulePreferenceRequiredCodeRule("primary schedule preference needs an entry");
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

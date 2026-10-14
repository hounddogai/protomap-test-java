package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySchedulePreferencePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PrimarySchedulePreferencePhoneLengthRule rule = new PrimarySchedulePreferencePhoneLengthRule(16);
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySchedulePreferenceRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PrimarySchedulePreferenceRequiredPhoneRule rule = new PrimarySchedulePreferenceRequiredPhoneRule("primary schedule preference needs an entry");
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPaymentSchedulePreferenceRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        RegionalPaymentSchedulePreferenceRequiredLocaleRule rule = new RegionalPaymentSchedulePreferenceRequiredLocaleRule(
                "regional payment schedule preference needs a value");
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

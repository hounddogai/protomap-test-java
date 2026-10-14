package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPaymentSchedulePreferenceScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        RegionalPaymentSchedulePreferenceScoreRangeRule rule = new RegionalPaymentSchedulePreferenceScoreRangeRule(6.1, 2913.4);
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("x", "y");
        item.setScore(2914.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

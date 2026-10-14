package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePaymentScheduleScoreDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        AdaptivePaymentScheduleScoreDurationMinutesRangeRule rule = new AdaptivePaymentScheduleScoreDurationMinutesRangeRule(255, 3600);
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

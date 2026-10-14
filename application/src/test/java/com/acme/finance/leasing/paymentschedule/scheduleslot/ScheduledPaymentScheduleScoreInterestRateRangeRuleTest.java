package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleScoreInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ScheduledPaymentScheduleScoreInterestRateRangeRule rule = new ScheduledPaymentScheduleScoreInterestRateRangeRule(2.8, 2787.6);
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("x", "y");
        item.setInterestRate(2789.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

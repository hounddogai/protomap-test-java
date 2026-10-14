package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleScoreLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ScheduledPaymentScheduleScoreLocaleLengthRule rule = new ScheduledPaymentScheduleScoreLocaleLengthRule(1000);
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("x", "y");
        item.setLocale("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

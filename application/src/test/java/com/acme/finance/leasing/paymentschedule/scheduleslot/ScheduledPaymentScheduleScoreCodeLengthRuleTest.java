package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledPaymentScheduleScoreCodeLengthRule rule = new ScheduledPaymentScheduleScoreCodeLengthRule(32);
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

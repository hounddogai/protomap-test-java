package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePaymentScheduleScoreTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AdaptivePaymentScheduleScoreTitleLengthRule rule = new AdaptivePaymentScheduleScoreTitleLengthRule(80);
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

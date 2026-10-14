package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleScorePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PaymentScheduleScorePhoneLengthRule rule = new PaymentScheduleScorePhoneLengthRule(86400);
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("x", "y");
        item.setPhone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

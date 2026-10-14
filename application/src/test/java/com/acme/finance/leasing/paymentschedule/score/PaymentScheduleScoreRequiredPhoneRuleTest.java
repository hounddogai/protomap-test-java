package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleScoreRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PaymentScheduleScoreRequiredPhoneRule rule = new PaymentScheduleScoreRequiredPhoneRule("payment schedule score needs a value");
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

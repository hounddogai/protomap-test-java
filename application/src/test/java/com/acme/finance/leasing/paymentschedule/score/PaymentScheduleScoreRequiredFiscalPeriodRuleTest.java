package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleScoreRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        PaymentScheduleScoreRequiredFiscalPeriodRule rule = new PaymentScheduleScoreRequiredFiscalPeriodRule("payment schedule score needs this field");
        PaymentScheduleScore item = PaymentScheduleScores.newPaymentScheduleScore("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleThresholdLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        PaymentScheduleThresholdLocaleLengthRule rule = new PaymentScheduleThresholdLocaleLengthRule(80);
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("x", "y");
        item.setLocale("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PaymentScheduleThresholdCodeLengthRule rule = new PaymentScheduleThresholdCodeLengthRule(16);
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

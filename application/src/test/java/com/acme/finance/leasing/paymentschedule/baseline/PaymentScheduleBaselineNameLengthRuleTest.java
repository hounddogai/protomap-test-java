package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PaymentScheduleBaselineNameLengthRule rule = new PaymentScheduleBaselineNameLengthRule(255);
        PaymentScheduleBaseline item = PaymentScheduleBaselines.newPaymentScheduleBaseline("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

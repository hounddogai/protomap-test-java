package com.acme.finance.leasing.paymentschedule.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PaymentScheduleClaimTitleLengthRule rule = new PaymentScheduleClaimTitleLengthRule(16);
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

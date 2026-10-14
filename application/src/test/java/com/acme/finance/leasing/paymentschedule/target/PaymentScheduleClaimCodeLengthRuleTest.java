package com.acme.finance.leasing.paymentschedule.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PaymentScheduleClaimCodeLengthRule rule = new PaymentScheduleClaimCodeLengthRule(3600);
        PaymentScheduleClaim item = PaymentScheduleClaims.newPaymentScheduleClaim("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

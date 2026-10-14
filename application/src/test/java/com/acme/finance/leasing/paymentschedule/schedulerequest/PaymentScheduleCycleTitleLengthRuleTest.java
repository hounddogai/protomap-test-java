package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PaymentScheduleCycleTitleLengthRule rule = new PaymentScheduleCycleTitleLengthRule(80);
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

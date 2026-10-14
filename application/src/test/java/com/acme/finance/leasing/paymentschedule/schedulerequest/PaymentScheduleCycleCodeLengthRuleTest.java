package com.acme.finance.leasing.paymentschedule.schedulerequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PaymentScheduleCycleCodeLengthRule rule = new PaymentScheduleCycleCodeLengthRule(120);
        PaymentScheduleCycle item = PaymentScheduleCycles.newPaymentScheduleCycle("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

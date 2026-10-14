package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        PaymentScheduleOverrideCountryLengthRule rule = new PaymentScheduleOverrideCountryLengthRule(120);
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("x", "y");
        item.setCountry("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

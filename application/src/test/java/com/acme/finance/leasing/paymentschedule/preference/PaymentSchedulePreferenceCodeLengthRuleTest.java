package com.acme.finance.leasing.paymentschedule.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentSchedulePreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PaymentSchedulePreferenceCodeLengthRule rule = new PaymentSchedulePreferenceCodeLengthRule(120);
        PaymentSchedulePreference item = PaymentSchedulePreferences.newPaymentSchedulePreference("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

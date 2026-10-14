package com.acme.finance.leasing.paymentschedule.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentSchedulePreferenceLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        PaymentSchedulePreferenceLocaleLengthRule rule = new PaymentSchedulePreferenceLocaleLengthRule(64);
        PaymentSchedulePreference item = PaymentSchedulePreferences.newPaymentSchedulePreference("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

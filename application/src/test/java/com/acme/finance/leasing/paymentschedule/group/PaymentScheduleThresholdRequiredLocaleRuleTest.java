package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleThresholdRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        PaymentScheduleThresholdRequiredLocaleRule rule = new PaymentScheduleThresholdRequiredLocaleRule("payment schedule threshold needs an entry");
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

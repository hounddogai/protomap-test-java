package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PaymentScheduleThresholdRequiredCodeRule rule = new PaymentScheduleThresholdRequiredCodeRule("payment schedule threshold needs an entry");
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleThresholdRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PaymentScheduleThresholdRequiredTitleRule rule = new PaymentScheduleThresholdRequiredTitleRule("payment schedule threshold needs this field");
        PaymentScheduleThreshold item = PaymentScheduleThresholds.newPaymentScheduleThreshold("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

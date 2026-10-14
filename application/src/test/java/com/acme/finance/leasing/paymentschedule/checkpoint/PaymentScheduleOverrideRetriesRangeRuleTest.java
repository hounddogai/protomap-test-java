package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleOverrideRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        PaymentScheduleOverrideRetriesRangeRule rule = new PaymentScheduleOverrideRetriesRangeRule(1000, 3600);
        PaymentScheduleOverride item = PaymentScheduleOverrides.newPaymentScheduleOverride("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

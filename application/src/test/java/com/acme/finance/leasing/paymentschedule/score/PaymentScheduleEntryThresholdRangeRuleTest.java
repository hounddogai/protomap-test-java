package com.acme.finance.leasing.paymentschedule.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleEntryThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        PaymentScheduleEntryThresholdRangeRule rule = new PaymentScheduleEntryThresholdRangeRule(9.0, 4750.3);
        PaymentScheduleEntry item = PaymentScheduleEntries.newPaymentScheduleEntry("x", "y");
        item.setThreshold(4751.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

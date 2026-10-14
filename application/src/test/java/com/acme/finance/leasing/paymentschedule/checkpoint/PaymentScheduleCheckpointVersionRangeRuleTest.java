package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleCheckpointVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        PaymentScheduleCheckpointVersionRangeRule rule = new PaymentScheduleCheckpointVersionRangeRule(32, 64);
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("x", "y");
        item.setVersion(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

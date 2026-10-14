package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleCheckpointContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        PaymentScheduleCheckpointContactEmailLengthRule rule = new PaymentScheduleCheckpointContactEmailLengthRule(3600);
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("x", "y");
        item.setContactEmail("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

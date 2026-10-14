package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleCheckpointChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        WeightedPaymentScheduleCheckpointChannelLengthRule rule = new WeightedPaymentScheduleCheckpointChannelLengthRule(86400);
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

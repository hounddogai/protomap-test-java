package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleCheckpointContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        WeightedPaymentScheduleCheckpointContactEmailLengthRule rule = new WeightedPaymentScheduleCheckpointContactEmailLengthRule(86400);
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

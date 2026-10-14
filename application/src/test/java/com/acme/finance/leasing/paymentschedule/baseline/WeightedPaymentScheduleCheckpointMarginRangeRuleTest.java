package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleCheckpointMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        WeightedPaymentScheduleCheckpointMarginRangeRule rule = new WeightedPaymentScheduleCheckpointMarginRangeRule(1.0, 251.5);
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("x", "y");
        item.setMargin(253.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

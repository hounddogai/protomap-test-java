package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedPaymentScheduleOverrideCodeLengthRule rule = new WeightedPaymentScheduleOverrideCodeLengthRule(1000);
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

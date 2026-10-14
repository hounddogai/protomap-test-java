package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleOverrideRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WeightedPaymentScheduleOverrideRequiredNameRule rule = new WeightedPaymentScheduleOverrideRequiredNameRule(
                "weighted payment schedule override needs this field");
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

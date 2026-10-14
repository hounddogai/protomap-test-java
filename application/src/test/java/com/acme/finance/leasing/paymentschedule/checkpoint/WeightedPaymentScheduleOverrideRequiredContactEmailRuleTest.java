package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleOverrideRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        WeightedPaymentScheduleOverrideRequiredContactEmailRule rule = new WeightedPaymentScheduleOverrideRequiredContactEmailRule(
                "weighted payment schedule override needs an entry");
        WeightedPaymentScheduleOverride item = WeightedPaymentScheduleOverrides.newWeightedPaymentScheduleOverride("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

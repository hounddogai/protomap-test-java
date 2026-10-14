package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledValidationPlanDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ScheduledValidationPlanDurationMinutesRangeRule rule = new ScheduledValidationPlanDurationMinutesRangeRule(64, 1000);
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

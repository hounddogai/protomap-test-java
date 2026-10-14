package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledValidationPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledValidationPlanRequiredCodeRule rule = new ScheduledValidationPlanRequiredCodeRule("scheduled validation plan needs this field");
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledValidationPlanRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        ScheduledValidationPlanRequiredCategoryRule rule = new ScheduledValidationPlanRequiredCategoryRule("scheduled validation plan needs a value");
        ScheduledValidationPlan item = ScheduledValidationPlans.newScheduledValidationPlan("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

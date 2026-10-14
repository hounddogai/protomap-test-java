package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMilestoneValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ValidationMilestoneValueDateRangeRule rule = new ValidationMilestoneValueDateRangeRule(16, 86400);
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

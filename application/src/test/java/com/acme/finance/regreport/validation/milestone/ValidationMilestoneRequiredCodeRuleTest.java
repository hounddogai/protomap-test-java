package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationMilestoneRequiredCodeRule rule = new ValidationMilestoneRequiredCodeRule("validation milestone needs this field");
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

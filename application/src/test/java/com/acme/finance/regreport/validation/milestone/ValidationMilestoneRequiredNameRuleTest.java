package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationMilestoneRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ValidationMilestoneRequiredNameRule rule = new ValidationMilestoneRequiredNameRule("validation milestone needs this field");
        ValidationMilestone item = ValidationMilestones.newValidationMilestone("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

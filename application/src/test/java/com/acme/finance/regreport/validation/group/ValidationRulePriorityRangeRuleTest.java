package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRulePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        ValidationRulePriorityRangeRule rule = new ValidationRulePriorityRangeRule(255, 86400);
        ValidationRule item = ValidationRules.newValidationRule("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

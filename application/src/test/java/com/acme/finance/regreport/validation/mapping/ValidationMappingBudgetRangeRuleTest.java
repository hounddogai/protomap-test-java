package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationMappingBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ValidationMappingBudgetRangeRule rule = new ValidationMappingBudgetRangeRule(1.2, 3914.9);
        ValidationMapping item = ValidationMappings.newValidationMapping("x", "y");
        item.setBudget(3916.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

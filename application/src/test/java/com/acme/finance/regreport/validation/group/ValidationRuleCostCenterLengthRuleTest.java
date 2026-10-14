package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationRuleCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ValidationRuleCostCenterLengthRule rule = new ValidationRuleCostCenterLengthRule(32);
        ValidationRule item = ValidationRules.newValidationRule("x", "y");
        item.setCostCenter("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

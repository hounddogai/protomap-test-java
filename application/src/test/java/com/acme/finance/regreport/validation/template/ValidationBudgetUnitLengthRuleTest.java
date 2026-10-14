package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBudgetUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ValidationBudgetUnitLengthRule rule = new ValidationBudgetUnitLengthRule(80);
        ValidationBudget item = ValidationBudgets.newValidationBudget("x", "y");
        item.setUnit("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBudgetPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ValidationBudgetPhoneLengthRule rule = new ValidationBudgetPhoneLengthRule(120);
        ValidationBudget item = ValidationBudgets.newValidationBudget("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

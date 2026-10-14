package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBudgetRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        ValidationBudgetRequiredUnitRule rule = new ValidationBudgetRequiredUnitRule("validation budget needs an entry");
        ValidationBudget item = ValidationBudgets.newValidationBudget("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

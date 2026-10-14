package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationBudgetScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ValidationBudgetScoreRangeRule rule = new ValidationBudgetScoreRangeRule(8.4, 89.2);
        ValidationBudget item = ValidationBudgets.newValidationBudget("x", "y");
        item.setScore(90.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

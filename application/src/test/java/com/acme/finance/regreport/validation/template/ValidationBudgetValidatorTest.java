package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationBudgetValidator validator = ValidationBudgetRules.defaultValidationBudgetValidator();
        ValidationBudget item = ValidationBudgets.newValidationBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

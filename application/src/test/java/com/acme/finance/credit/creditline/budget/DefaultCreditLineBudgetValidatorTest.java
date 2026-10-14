package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultCreditLineBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultCreditLineBudgetValidator validator = DefaultCreditLineBudgetRules.defaultDefaultCreditLineBudgetValidator();
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

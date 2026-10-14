package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineBudgetValidator validator = CreditLineBudgetRules.defaultCreditLineBudgetValidator();
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

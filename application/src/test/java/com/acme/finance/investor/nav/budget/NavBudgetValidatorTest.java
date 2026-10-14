package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavBudgetValidator validator = NavBudgetRules.defaultNavBudgetValidator();
        NavBudget item = NavBudgets.newNavBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

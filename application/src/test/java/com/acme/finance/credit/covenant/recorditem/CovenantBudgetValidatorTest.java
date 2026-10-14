package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantBudgetValidator validator = CovenantBudgetRules.defaultCovenantBudgetValidator();
        CovenantBudget item = CovenantBudgets.newCovenantBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

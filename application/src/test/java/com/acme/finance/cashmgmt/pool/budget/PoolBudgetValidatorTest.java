package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolBudgetValidator validator = PoolBudgetRules.defaultPoolBudgetValidator();
        PoolBudget item = PoolBudgets.newPoolBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

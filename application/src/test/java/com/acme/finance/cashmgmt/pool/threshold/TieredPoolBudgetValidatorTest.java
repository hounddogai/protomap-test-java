package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPoolBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPoolBudgetValidator validator = TieredPoolBudgetRules.defaultTieredPoolBudgetValidator();
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

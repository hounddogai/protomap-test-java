package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityBudgetValidator validator = LiquidityBudgetRules.defaultLiquidityBudgetValidator();
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}

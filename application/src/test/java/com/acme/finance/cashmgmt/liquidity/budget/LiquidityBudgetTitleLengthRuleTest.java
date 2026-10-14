package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityBudgetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LiquidityBudgetTitleLengthRule rule = new LiquidityBudgetTitleLengthRule(64);
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

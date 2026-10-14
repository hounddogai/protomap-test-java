package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityBudgetTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        LiquidityBudgetTimezoneLengthRule rule = new LiquidityBudgetTimezoneLengthRule(86400);
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("x", "y");
        item.setTimezone("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

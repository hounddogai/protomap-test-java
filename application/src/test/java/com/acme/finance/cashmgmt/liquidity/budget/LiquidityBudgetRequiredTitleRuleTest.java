package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LiquidityBudgetRequiredTitleRule rule = new LiquidityBudgetRequiredTitleRule("liquidity budget needs an entry");
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

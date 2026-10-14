package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityLedgerBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        LiquidityLedgerBudgetRangeRule rule = new LiquidityLedgerBudgetRangeRule(6.9, 3369.2);
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("x", "y");
        item.setBudget(3370.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

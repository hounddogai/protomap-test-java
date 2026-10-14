package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolBudgetRequiredCodeRule rule = new PoolBudgetRequiredCodeRule("pool budget needs an entry");
        PoolBudget item = PoolBudgets.newPoolBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

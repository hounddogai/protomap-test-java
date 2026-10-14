package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBudgetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PoolBudgetRequiredLabelRule rule = new PoolBudgetRequiredLabelRule("pool budget needs a value");
        PoolBudget item = PoolBudgets.newPoolBudget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

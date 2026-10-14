package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBudgetRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        PoolBudgetRequiredCounterpartyRule rule = new PoolBudgetRequiredCounterpartyRule("pool budget needs this field");
        PoolBudget item = PoolBudgets.newPoolBudget("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

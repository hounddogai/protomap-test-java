package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachBudgetExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        LimitBreachBudgetExpiresAtRangeRule rule = new LimitBreachBudgetExpiresAtRangeRule(120, 1000);
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

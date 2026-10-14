package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachBudgetScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        LimitBreachBudgetScoreRangeRule rule = new LimitBreachBudgetScoreRangeRule(3.0, 225.8);
        LimitBreachBudget item = LimitBreachBudgets.newLimitBreachBudget("x", "y");
        item.setScore(227.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

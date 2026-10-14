package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBudgetEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        NavBudgetEndsAtRangeRule rule = new NavBudgetEndsAtRangeRule(64, 86400);
        NavBudget item = NavBudgets.newNavBudget("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

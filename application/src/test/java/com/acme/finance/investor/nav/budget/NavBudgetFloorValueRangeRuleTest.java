package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavBudgetFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        NavBudgetFloorValueRangeRule rule = new NavBudgetFloorValueRangeRule(5.9, 2998.4);
        NavBudget item = NavBudgets.newNavBudget("x", "y");
        item.setFloorValue(2999.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

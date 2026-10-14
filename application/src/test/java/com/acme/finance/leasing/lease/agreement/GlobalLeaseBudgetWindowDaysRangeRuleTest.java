package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseBudgetWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        GlobalLeaseBudgetWindowDaysRangeRule rule = new GlobalLeaseBudgetWindowDaysRangeRule(16, 1000);
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("x", "y");
        item.setWindowDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

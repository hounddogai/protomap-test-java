package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLeaseBudgetWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PrimaryLeaseBudgetWindowDaysRangeRule rule = new PrimaryLeaseBudgetWindowDaysRangeRule(32, 64);
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("x", "y");
        item.setWindowDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

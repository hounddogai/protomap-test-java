package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitEntryBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        SpendLimitEntryBudgetRangeRule rule = new SpendLimitEntryBudgetRangeRule(9.6, 731.6);
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("x", "y");
        item.setBudget(733.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

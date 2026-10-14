package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitScheduleBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        SpendLimitScheduleBudgetRangeRule rule = new SpendLimitScheduleBudgetRangeRule(4.4, 915.9);
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("x", "y");
        item.setBudget(917.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

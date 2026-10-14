package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitScheduleInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        SpendLimitScheduleInterestRateRangeRule rule = new SpendLimitScheduleInterestRateRangeRule(8.9, 1713.7);
        SpendLimitSchedule item = SpendLimitSchedules.newSpendLimitSchedule("x", "y");
        item.setInterestRate(1715.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTargetWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        AccrualTargetWindowDaysRangeRule rule = new AccrualTargetWindowDaysRangeRule(32, 86400);
        AccrualTarget item = AccrualTargets.newAccrualTarget("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

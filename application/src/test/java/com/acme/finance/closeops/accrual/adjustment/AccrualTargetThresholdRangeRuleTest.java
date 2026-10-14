package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualTargetThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        AccrualTargetThresholdRangeRule rule = new AccrualTargetThresholdRangeRule(5.8, 3592.1);
        AccrualTarget item = AccrualTargets.newAccrualTarget("x", "y");
        item.setThreshold(3593.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitEntryExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        SpendLimitEntryExposureRangeRule rule = new SpendLimitEntryExposureRangeRule(1.4, 2630.9);
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("x", "y");
        item.setExposure(2632.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

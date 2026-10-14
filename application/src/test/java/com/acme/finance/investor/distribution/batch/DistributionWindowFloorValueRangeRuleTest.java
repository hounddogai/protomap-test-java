package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionWindowFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        DistributionWindowFloorValueRangeRule rule = new DistributionWindowFloorValueRangeRule(2.9, 1465.7);
        DistributionWindow item = DistributionWindows.newDistributionWindow("x", "y");
        item.setFloorValue(1467.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

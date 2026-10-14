package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionBundleRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        DistributionBundleRateRangeRule rule = new DistributionBundleRateRangeRule(1.2, 413.6);
        DistributionBundle item = DistributionBundles.newDistributionBundle("x", "y");
        item.setRate(415.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

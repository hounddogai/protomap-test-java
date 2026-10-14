package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionSegmentInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        DistributionSegmentInterestRateRangeRule rule = new DistributionSegmentInterestRateRangeRule(2.2, 2578.9);
        DistributionSegment item = DistributionSegments.newDistributionSegment("x", "y");
        item.setInterestRate(2580.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

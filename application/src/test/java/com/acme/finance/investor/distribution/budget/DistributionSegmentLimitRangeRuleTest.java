package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionSegmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        DistributionSegmentLimitRangeRule rule = new DistributionSegmentLimitRangeRule(255, 86400);
        DistributionSegment item = DistributionSegments.newDistributionSegment("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.distribution.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultDistributionOverrideSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        DefaultDistributionOverrideSegmentLengthRule rule = new DefaultDistributionOverrideSegmentLengthRule(1000);
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("x", "y");
        item.setSegment("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

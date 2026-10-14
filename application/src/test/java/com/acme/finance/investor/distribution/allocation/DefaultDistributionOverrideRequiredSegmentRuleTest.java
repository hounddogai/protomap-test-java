package com.acme.finance.investor.distribution.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultDistributionOverrideRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        DefaultDistributionOverrideRequiredSegmentRule rule = new DefaultDistributionOverrideRequiredSegmentRule("default distribution override needs a value");
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

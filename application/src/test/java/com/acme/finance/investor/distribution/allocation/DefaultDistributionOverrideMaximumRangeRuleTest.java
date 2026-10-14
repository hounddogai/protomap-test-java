package com.acme.finance.investor.distribution.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDistributionOverrideMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        DefaultDistributionOverrideMaximumRangeRule rule = new DefaultDistributionOverrideMaximumRangeRule(8.0, 2398.0);
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("x", "y");
        item.setMaximum(2399.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

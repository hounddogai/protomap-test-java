package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionOverrideChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        DistributionOverrideChannelLengthRule rule = new DistributionOverrideChannelLengthRule(32);
        DistributionOverride item = DistributionOverrides.newDistributionOverride("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

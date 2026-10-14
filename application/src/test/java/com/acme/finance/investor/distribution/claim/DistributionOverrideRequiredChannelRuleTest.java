package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionOverrideRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        DistributionOverrideRequiredChannelRule rule = new DistributionOverrideRequiredChannelRule("distribution override needs a value");
        DistributionOverride item = DistributionOverrides.newDistributionOverride("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

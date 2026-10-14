package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionOverrideRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        DistributionOverrideRequiredTimezoneRule rule = new DistributionOverrideRequiredTimezoneRule("distribution override needs this field");
        DistributionOverride item = DistributionOverrides.newDistributionOverride("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

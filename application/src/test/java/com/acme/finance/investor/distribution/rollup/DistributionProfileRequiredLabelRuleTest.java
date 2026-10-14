package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        DistributionProfileRequiredLabelRule rule = new DistributionProfileRequiredLabelRule("distribution profile needs this field");
        DistributionProfile item = DistributionProfiles.newDistributionProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

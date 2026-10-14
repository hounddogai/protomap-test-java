package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LegacyDistributionEstimateNameLengthRule rule = new LegacyDistributionEstimateNameLengthRule(255);
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

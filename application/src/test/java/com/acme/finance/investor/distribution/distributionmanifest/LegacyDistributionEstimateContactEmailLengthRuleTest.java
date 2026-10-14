package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        LegacyDistributionEstimateContactEmailLengthRule rule = new LegacyDistributionEstimateContactEmailLengthRule(64);
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("x", "y");
        item.setContactEmail("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

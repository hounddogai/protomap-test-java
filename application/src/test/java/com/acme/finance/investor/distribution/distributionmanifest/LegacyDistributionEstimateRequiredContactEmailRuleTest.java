package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        LegacyDistributionEstimateRequiredContactEmailRule rule = new LegacyDistributionEstimateRequiredContactEmailRule("legacy distribution estimate needs an entry");
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

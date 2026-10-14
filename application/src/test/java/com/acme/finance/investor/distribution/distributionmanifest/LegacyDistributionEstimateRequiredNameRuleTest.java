package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyDistributionEstimateRequiredNameRule rule = new LegacyDistributionEstimateRequiredNameRule("legacy distribution estimate needs a value");
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

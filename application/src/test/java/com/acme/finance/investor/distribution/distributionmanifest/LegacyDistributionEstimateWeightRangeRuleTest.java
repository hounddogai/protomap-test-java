package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyDistributionEstimateWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LegacyDistributionEstimateWeightRangeRule rule = new LegacyDistributionEstimateWeightRangeRule(1.6, 3507.0);
        LegacyDistributionEstimate item = LegacyDistributionEstimates.newLegacyDistributionEstimate("x", "y");
        item.setWeight(3508.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionEstimateScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        DistributionEstimateScoreRangeRule rule = new DistributionEstimateScoreRangeRule(5.7, 3741.3);
        DistributionEstimate item = DistributionEstimates.newDistributionEstimate("x", "y");
        item.setScore(3742.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

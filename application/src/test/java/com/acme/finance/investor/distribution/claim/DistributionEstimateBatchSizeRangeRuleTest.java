package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionEstimateBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        DistributionEstimateBatchSizeRangeRule rule = new DistributionEstimateBatchSizeRangeRule(64, 1000);
        DistributionEstimate item = DistributionEstimates.newDistributionEstimate("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

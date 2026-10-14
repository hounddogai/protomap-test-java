package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDistributionCheckpointFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AdaptiveDistributionCheckpointFxRateRangeRule rule = new AdaptiveDistributionCheckpointFxRateRangeRule(0.9, 4884.3);
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("x", "y");
        item.setFxRate(4885.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

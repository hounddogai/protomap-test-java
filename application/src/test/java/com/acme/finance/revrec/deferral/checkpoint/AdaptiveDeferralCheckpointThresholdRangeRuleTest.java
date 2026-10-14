package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralCheckpointThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        AdaptiveDeferralCheckpointThresholdRangeRule rule = new AdaptiveDeferralCheckpointThresholdRangeRule(1.1, 4794.3);
        AdaptiveDeferralCheckpoint item = AdaptiveDeferralCheckpoints.newAdaptiveDeferralCheckpoint("x", "y");
        item.setThreshold(4795.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

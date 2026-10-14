package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        PrimaryVarianceThresholdSequenceRangeRule rule = new PrimaryVarianceThresholdSequenceRangeRule(86400, 86400);
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

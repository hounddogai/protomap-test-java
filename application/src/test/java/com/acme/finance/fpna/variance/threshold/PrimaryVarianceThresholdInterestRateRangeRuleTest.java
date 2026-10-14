package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PrimaryVarianceThresholdInterestRateRangeRule rule = new PrimaryVarianceThresholdInterestRateRangeRule(5.6, 3758.7);
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("x", "y");
        item.setInterestRate(3760.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

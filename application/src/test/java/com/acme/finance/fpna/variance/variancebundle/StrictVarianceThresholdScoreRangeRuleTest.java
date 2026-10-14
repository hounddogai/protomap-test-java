package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictVarianceThresholdScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        StrictVarianceThresholdScoreRangeRule rule = new StrictVarianceThresholdScoreRangeRule(8.9, 2369.8);
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("x", "y");
        item.setScore(2371.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

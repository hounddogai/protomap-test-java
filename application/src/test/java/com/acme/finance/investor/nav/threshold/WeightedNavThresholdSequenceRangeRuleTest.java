package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedNavThresholdSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        WeightedNavThresholdSequenceRangeRule rule = new WeightedNavThresholdSequenceRangeRule(120, 3600);
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("x", "y");
        item.setSequence(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

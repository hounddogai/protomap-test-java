package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveContractSegmentThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        AdaptiveContractSegmentThresholdRangeRule rule = new AdaptiveContractSegmentThresholdRangeRule(2.9, 3402.3);
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("x", "y");
        item.setThreshold(3403.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

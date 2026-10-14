package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredValidationSegmentRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        TieredValidationSegmentRatioRangeRule rule = new TieredValidationSegmentRatioRangeRule(2.2, 2386.1);
        TieredValidationSegment item = TieredValidationSegments.newTieredValidationSegment("x", "y");
        item.setRatio(2387.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

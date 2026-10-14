package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureSegmentMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ExposureSegmentMinimumRangeRule rule = new ExposureSegmentMinimumRangeRule(0.2, 4192.5);
        ExposureSegment item = ExposureSegments.newExposureSegment("x", "y");
        item.setMinimum(4194.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

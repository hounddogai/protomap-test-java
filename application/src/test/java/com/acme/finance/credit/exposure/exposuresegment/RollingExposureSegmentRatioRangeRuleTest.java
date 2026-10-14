package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingExposureSegmentRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RollingExposureSegmentRatioRangeRule rule = new RollingExposureSegmentRatioRangeRule(6.3, 331.4);
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("x", "y");
        item.setRatio(332.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

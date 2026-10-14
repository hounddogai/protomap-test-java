package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingExposureSegmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RollingExposureSegmentSummaryLengthRule rule = new RollingExposureSegmentSummaryLengthRule(3600);
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("x", "y");
        item.setSummary("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

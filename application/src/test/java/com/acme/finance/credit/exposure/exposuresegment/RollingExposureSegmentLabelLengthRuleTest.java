package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingExposureSegmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingExposureSegmentLabelLengthRule rule = new RollingExposureSegmentLabelLengthRule(64);
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

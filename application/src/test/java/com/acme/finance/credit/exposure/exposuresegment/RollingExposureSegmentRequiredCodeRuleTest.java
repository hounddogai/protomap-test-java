package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingExposureSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingExposureSegmentRequiredCodeRule rule = new RollingExposureSegmentRequiredCodeRule("rolling exposure segment needs this field");
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureSegmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ExposureSegmentRequiredLabelRule rule = new ExposureSegmentRequiredLabelRule("exposure segment needs a value");
        ExposureSegment item = ExposureSegments.newExposureSegment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

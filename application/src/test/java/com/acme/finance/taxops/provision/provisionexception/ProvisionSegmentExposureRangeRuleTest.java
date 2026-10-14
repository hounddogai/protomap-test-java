package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionSegmentExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ProvisionSegmentExposureRangeRule rule = new ProvisionSegmentExposureRangeRule(0.7, 2399.3);
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("x", "y");
        item.setExposure(2400.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingSegmentExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        BillingSegmentExposureRangeRule rule = new BillingSegmentExposureRangeRule(5.7, 4184.1);
        BillingSegment item = BillingSegments.newBillingSegment("x", "y");
        item.setExposure(4185.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

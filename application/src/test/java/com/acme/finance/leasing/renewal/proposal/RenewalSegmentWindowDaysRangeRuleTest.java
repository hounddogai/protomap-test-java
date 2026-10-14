package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalSegmentWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        RenewalSegmentWindowDaysRangeRule rule = new RenewalSegmentWindowDaysRangeRule(3600, 86400);
        RenewalSegment item = RenewalSegments.newRenewalSegment("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

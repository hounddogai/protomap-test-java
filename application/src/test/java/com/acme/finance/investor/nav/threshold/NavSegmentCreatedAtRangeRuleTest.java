package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavSegmentCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        NavSegmentCreatedAtRangeRule rule = new NavSegmentCreatedAtRangeRule(32, 255);
        NavSegment item = NavSegments.newNavSegment("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

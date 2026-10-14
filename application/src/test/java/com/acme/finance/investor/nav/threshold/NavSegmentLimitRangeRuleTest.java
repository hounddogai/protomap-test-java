package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavSegmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        NavSegmentLimitRangeRule rule = new NavSegmentLimitRangeRule(120, 3600);
        NavSegment item = NavSegments.newNavSegment("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingSegmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalBillingSegmentTitleLengthRule rule = new RegionalBillingSegmentTitleLengthRule(1000);
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

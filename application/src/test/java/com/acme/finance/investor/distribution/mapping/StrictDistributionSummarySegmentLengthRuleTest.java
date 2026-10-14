package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDistributionSummarySegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        StrictDistributionSummarySegmentLengthRule rule = new StrictDistributionSummarySegmentLengthRule(3600);
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("x", "y");
        item.setSegment("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

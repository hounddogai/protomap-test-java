package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSegmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        ConsolidationSegmentSummaryLengthRule rule = new ConsolidationSegmentSummaryLengthRule(80);
        ConsolidationSegment item = ConsolidationSegments.newConsolidationSegment("x", "y");
        item.setSummary("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

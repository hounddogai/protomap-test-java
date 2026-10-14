package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ConsolidationSegmentCodeLengthRule rule = new ConsolidationSegmentCodeLengthRule(3600);
        ConsolidationSegment item = ConsolidationSegments.newConsolidationSegment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

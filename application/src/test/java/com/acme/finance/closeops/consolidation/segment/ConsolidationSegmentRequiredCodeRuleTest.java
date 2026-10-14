package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ConsolidationSegmentRequiredCodeRule rule = new ConsolidationSegmentRequiredCodeRule("consolidation segment needs a value");
        ConsolidationSegment item = ConsolidationSegments.newConsolidationSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

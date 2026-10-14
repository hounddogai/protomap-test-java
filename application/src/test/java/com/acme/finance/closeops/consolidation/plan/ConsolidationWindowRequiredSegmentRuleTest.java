package com.acme.finance.closeops.consolidation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationWindowRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ConsolidationWindowRequiredSegmentRule rule = new ConsolidationWindowRequiredSegmentRule("consolidation window needs a value");
        ConsolidationWindow item = ConsolidationWindows.newConsolidationWindow("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

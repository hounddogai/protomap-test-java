package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictEliminationSegmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictEliminationSegmentRequiredTitleRule rule = new StrictEliminationSegmentRequiredTitleRule("strict elimination segment needs a value");
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

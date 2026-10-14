package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictEliminationSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictEliminationSegmentRequiredCodeRule rule = new StrictEliminationSegmentRequiredCodeRule("strict elimination segment needs an entry");
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

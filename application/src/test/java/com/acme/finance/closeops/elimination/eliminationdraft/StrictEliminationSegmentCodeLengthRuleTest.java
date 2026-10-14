package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictEliminationSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictEliminationSegmentCodeLengthRule rule = new StrictEliminationSegmentCodeLengthRule(1000);
        StrictEliminationSegment item = StrictEliminationSegments.newStrictEliminationSegment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

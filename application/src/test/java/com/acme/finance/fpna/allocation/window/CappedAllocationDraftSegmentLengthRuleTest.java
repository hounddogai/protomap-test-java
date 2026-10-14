package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationDraftSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        CappedAllocationDraftSegmentLengthRule rule = new CappedAllocationDraftSegmentLengthRule(80);
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

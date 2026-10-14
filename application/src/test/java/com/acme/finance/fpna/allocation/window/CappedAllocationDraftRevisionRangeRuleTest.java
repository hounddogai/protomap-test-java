package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationDraftRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        CappedAllocationDraftRevisionRangeRule rule = new CappedAllocationDraftRevisionRangeRule(255, 255);
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

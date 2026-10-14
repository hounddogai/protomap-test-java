package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAllocationDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedAllocationDraftCodeLengthRule rule = new CappedAllocationDraftCodeLengthRule(3600);
        CappedAllocationDraft item = CappedAllocationDrafts.newCappedAllocationDraft("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

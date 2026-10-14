package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationDraftLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AllocationDraftLabelLengthRule rule = new AllocationDraftLabelLengthRule(3600);
        AllocationDraft item = AllocationDrafts.newAllocationDraft("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

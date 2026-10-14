package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRightOfUseAllocationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingRightOfUseAllocationTitleLengthRule rule = new PendingRightOfUseAllocationTitleLengthRule(120);
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

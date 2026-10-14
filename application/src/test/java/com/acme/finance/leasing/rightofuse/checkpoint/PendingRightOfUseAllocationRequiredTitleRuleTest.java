package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingRightOfUseAllocationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingRightOfUseAllocationRequiredTitleRule rule = new PendingRightOfUseAllocationRequiredTitleRule("pending right of use allocation needs this field");
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

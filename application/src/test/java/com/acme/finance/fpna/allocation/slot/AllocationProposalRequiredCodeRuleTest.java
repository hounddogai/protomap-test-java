package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationProposalRequiredCodeRule rule = new AllocationProposalRequiredCodeRule("allocation proposal needs this field");
        AllocationProposal item = AllocationProposals.newAllocationProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

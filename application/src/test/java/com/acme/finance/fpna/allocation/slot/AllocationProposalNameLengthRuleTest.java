package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationProposalNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationProposalNameLengthRule rule = new AllocationProposalNameLengthRule(86400);
        AllocationProposal item = AllocationProposals.newAllocationProposal("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

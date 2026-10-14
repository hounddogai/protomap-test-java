package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProposalVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        AllocationProposalVersionRangeRule rule = new AllocationProposalVersionRangeRule(80, 80);
        AllocationProposal item = AllocationProposals.newAllocationProposal("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

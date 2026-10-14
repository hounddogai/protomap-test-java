package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationProposalTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        AllocationProposalTimezoneLengthRule rule = new AllocationProposalTimezoneLengthRule(64);
        AllocationProposal item = AllocationProposals.newAllocationProposal("x", "y");
        item.setTimezone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

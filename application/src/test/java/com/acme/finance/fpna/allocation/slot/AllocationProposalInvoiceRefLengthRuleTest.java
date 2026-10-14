package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationProposalInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        AllocationProposalInvoiceRefLengthRule rule = new AllocationProposalInvoiceRefLengthRule(80);
        AllocationProposal item = AllocationProposals.newAllocationProposal("x", "y");
        item.setInvoiceRef("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

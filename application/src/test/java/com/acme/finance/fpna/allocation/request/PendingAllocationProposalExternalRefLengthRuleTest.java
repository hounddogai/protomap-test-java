package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAllocationProposalExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PendingAllocationProposalExternalRefLengthRule rule = new PendingAllocationProposalExternalRefLengthRule(86400);
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

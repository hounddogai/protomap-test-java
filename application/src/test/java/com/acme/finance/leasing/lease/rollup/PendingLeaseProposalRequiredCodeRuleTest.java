package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLeaseProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingLeaseProposalRequiredCodeRule rule = new PendingLeaseProposalRequiredCodeRule("pending lease proposal needs this field");
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

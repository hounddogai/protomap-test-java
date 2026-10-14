package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLeaseProposalTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingLeaseProposalTitleLengthRule rule = new PendingLeaseProposalTitleLengthRule(1000);
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

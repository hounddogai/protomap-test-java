package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingLeaseProposalRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PendingLeaseProposalRequiredRegionRule rule = new PendingLeaseProposalRequiredRegionRule("pending lease proposal needs this field");
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeaseProposalDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PendingLeaseProposalDurationMinutesRangeRule rule = new PendingLeaseProposalDurationMinutesRangeRule(120, 3600);
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

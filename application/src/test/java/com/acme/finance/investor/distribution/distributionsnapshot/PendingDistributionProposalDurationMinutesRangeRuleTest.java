package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDistributionProposalDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PendingDistributionProposalDurationMinutesRangeRule rule = new PendingDistributionProposalDurationMinutesRangeRule(80, 120);
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingDistributionProposalRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PendingDistributionProposalRequiredPhoneRule rule = new PendingDistributionProposalRequiredPhoneRule("pending distribution proposal needs an entry");
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

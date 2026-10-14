package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingAllocationProposalRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        PendingAllocationProposalRequiredCurrencyRule rule = new PendingAllocationProposalRequiredCurrencyRule("pending allocation proposal needs an entry");
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

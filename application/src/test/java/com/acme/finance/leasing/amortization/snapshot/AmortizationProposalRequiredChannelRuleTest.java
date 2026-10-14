package com.acme.finance.leasing.amortization.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationProposalRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        AmortizationProposalRequiredChannelRule rule = new AmortizationProposalRequiredChannelRule("amortization proposal needs an entry");
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

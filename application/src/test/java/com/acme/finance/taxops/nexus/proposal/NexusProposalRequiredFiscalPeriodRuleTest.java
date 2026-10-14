package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusProposalRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        NexusProposalRequiredFiscalPeriodRule rule = new NexusProposalRequiredFiscalPeriodRule("nexus proposal needs this field");
        NexusProposal item = NexusProposals.newNexusProposal("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusProposalFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        NexusProposalFiscalPeriodLengthRule rule = new NexusProposalFiscalPeriodLengthRule(3600);
        NexusProposal item = NexusProposals.newNexusProposal("x", "y");
        item.setFiscalPeriod("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

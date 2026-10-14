package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusProposalRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        NexusProposalRegionLengthRule rule = new NexusProposalRegionLengthRule(64);
        NexusProposal item = NexusProposals.newNexusProposal("x", "y");
        item.setRegion("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

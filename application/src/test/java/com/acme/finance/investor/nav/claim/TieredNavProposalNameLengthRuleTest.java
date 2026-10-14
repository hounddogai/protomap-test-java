package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredNavProposalNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredNavProposalNameLengthRule rule = new TieredNavProposalNameLengthRule(16);
        TieredNavProposal item = TieredNavProposals.newTieredNavProposal("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

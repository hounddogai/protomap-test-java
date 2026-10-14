package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavProposalSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        NavProposalSequenceRangeRule rule = new NavProposalSequenceRangeRule(120, 120);
        NavProposal item = NavProposals.newNavProposal("x", "y");
        item.setSequence(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

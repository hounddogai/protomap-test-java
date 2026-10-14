package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavProposalEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        NavProposalEndsAtRangeRule rule = new NavProposalEndsAtRangeRule(16, 80);
        NavProposal item = NavProposals.newNavProposal("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

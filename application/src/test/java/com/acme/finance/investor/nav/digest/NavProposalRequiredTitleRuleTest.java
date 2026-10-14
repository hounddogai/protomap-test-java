package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavProposalRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        NavProposalRequiredTitleRule rule = new NavProposalRequiredTitleRule("nav proposal needs an entry");
        NavProposal item = NavProposals.newNavProposal("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

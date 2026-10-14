package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavProposalValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        NavProposalValueDateRangeRule rule = new NavProposalValueDateRangeRule(80, 120);
        NavProposal item = NavProposals.newNavProposal("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

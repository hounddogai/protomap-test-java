package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalProposalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        JournalProposalLimitRangeRule rule = new JournalProposalLimitRangeRule(80, 1000);
        JournalProposal item = JournalProposals.newJournalProposal("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

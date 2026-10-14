package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalProposalPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        JournalProposalPriorityRangeRule rule = new JournalProposalPriorityRangeRule(64, 80);
        JournalProposal item = JournalProposals.newJournalProposal("x", "y");
        item.setPriority(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

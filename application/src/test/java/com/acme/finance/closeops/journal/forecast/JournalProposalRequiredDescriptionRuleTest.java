package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalProposalRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        JournalProposalRequiredDescriptionRule rule = new JournalProposalRequiredDescriptionRule("journal proposal needs an entry");
        JournalProposal item = JournalProposals.newJournalProposal("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

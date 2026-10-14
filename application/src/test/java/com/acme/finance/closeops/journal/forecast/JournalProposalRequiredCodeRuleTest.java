package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        JournalProposalRequiredCodeRule rule = new JournalProposalRequiredCodeRule("journal proposal needs an entry");
        JournalProposal item = JournalProposals.newJournalProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

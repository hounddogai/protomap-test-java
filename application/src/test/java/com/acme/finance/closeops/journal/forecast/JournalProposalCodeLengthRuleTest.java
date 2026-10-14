package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalProposalCodeLengthRule rule = new JournalProposalCodeLengthRule(3600);
        JournalProposal item = JournalProposals.newJournalProposal("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

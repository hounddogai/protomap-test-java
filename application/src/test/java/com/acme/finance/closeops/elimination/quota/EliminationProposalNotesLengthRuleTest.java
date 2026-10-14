package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationProposalNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        EliminationProposalNotesLengthRule rule = new EliminationProposalNotesLengthRule(86400);
        EliminationProposal item = EliminationProposals.newEliminationProposal("x", "y");
        item.setNotes("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationProposalRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        EliminationProposalRequiredNotesRule rule = new EliminationProposalRequiredNotesRule("elimination proposal needs this field");
        EliminationProposal item = EliminationProposals.newEliminationProposal("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationProposalExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        EliminationProposalExternalRefLengthRule rule = new EliminationProposalExternalRefLengthRule(3600);
        EliminationProposal item = EliminationProposals.newEliminationProposal("x", "y");
        item.setExternalRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationProposalRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        EliminationProposalRequiredExternalRefRule rule = new EliminationProposalRequiredExternalRefRule("elimination proposal needs an entry");
        EliminationProposal item = EliminationProposals.newEliminationProposal("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

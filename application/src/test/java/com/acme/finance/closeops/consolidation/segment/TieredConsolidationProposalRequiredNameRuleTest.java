package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredConsolidationProposalRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredConsolidationProposalRequiredNameRule rule = new TieredConsolidationProposalRequiredNameRule("tiered consolidation proposal needs an entry");
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

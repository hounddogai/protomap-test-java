package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredConsolidationProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredConsolidationProposalCodeLengthRule rule = new TieredConsolidationProposalCodeLengthRule(80);
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

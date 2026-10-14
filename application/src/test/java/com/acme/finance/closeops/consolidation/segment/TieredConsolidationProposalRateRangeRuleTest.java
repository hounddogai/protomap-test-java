package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredConsolidationProposalRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        TieredConsolidationProposalRateRangeRule rule = new TieredConsolidationProposalRateRangeRule(8.3, 3934.3);
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("x", "y");
        item.setRate(3935.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

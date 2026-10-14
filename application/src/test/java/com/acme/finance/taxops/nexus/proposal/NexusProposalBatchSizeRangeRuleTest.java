package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusProposalBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        NexusProposalBatchSizeRangeRule rule = new NexusProposalBatchSizeRangeRule(16, 120);
        NexusProposal item = NexusProposals.newNexusProposal("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

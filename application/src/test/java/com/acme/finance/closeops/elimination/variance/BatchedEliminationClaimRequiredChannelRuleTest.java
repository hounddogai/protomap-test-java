package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationClaimRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        BatchedEliminationClaimRequiredChannelRule rule = new BatchedEliminationClaimRequiredChannelRule("batched elimination claim needs an entry");
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

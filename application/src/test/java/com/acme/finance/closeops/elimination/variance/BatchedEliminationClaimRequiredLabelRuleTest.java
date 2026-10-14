package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedEliminationClaimRequiredLabelRule rule = new BatchedEliminationClaimRequiredLabelRule("batched elimination claim needs an entry");
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

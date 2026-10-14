package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedEliminationClaimRequiredCodeRule rule = new BatchedEliminationClaimRequiredCodeRule("batched elimination claim needs an entry");
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

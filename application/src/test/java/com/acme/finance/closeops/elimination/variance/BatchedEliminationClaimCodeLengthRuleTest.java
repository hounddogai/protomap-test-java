package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedEliminationClaimCodeLengthRule rule = new BatchedEliminationClaimCodeLengthRule(3600);
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

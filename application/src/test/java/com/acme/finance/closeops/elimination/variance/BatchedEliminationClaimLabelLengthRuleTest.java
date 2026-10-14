package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedEliminationClaimLabelLengthRule rule = new BatchedEliminationClaimLabelLengthRule(16);
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

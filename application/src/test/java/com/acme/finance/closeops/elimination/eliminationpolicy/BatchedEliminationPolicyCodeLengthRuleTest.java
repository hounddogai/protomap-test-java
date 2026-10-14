package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedEliminationPolicyCodeLengthRule rule = new BatchedEliminationPolicyCodeLengthRule(80);
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

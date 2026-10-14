package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        BatchedEliminationPolicyEntityCodeLengthRule rule = new BatchedEliminationPolicyEntityCodeLengthRule(64);
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

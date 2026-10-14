package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        BatchedEliminationPolicyRequiredEntityCodeRule rule = new BatchedEliminationPolicyRequiredEntityCodeRule("batched elimination policy needs an entry");
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

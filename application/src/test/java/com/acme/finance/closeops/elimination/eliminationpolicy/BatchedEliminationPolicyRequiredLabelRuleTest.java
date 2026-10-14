package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        BatchedEliminationPolicyRequiredLabelRule rule = new BatchedEliminationPolicyRequiredLabelRule("batched elimination policy needs a value");
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

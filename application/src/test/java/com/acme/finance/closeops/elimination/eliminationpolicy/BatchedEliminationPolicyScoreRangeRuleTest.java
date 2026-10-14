package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        BatchedEliminationPolicyScoreRangeRule rule = new BatchedEliminationPolicyScoreRangeRule(3.4, 1456.1);
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("x", "y");
        item.setScore(1457.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

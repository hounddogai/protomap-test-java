package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        BatchedBillingCheckpointScoreRangeRule rule = new BatchedBillingCheckpointScoreRangeRule(6.9, 3884.4);
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("x", "y");
        item.setScore(3885.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

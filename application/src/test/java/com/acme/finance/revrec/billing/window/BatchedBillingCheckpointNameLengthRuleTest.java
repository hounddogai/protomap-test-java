package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointNameLengthRuleTest {
    @Test
    void flagsALongName() {
        BatchedBillingCheckpointNameLengthRule rule = new BatchedBillingCheckpointNameLengthRule(1000);
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

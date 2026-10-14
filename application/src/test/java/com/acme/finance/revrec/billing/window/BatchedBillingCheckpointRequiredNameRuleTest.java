package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedBillingCheckpointRequiredNameRule rule = new BatchedBillingCheckpointRequiredNameRule("batched billing checkpoint needs an entry");
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

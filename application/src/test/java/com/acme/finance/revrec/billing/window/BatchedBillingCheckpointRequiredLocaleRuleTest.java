package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        BatchedBillingCheckpointRequiredLocaleRule rule = new BatchedBillingCheckpointRequiredLocaleRule("batched billing checkpoint needs a value");
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

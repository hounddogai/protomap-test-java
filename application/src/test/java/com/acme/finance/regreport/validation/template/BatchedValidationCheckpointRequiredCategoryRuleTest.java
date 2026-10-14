package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedValidationCheckpointRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        BatchedValidationCheckpointRequiredCategoryRule rule = new BatchedValidationCheckpointRequiredCategoryRule("batched validation checkpoint needs this field");
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

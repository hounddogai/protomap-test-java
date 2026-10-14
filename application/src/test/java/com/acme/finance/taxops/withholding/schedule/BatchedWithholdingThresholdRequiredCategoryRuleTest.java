package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedWithholdingThresholdRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        BatchedWithholdingThresholdRequiredCategoryRule rule = new BatchedWithholdingThresholdRequiredCategoryRule("batched withholding threshold needs an entry");
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

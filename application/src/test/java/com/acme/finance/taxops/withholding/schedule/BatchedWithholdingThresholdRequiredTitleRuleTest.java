package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedWithholdingThresholdRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        BatchedWithholdingThresholdRequiredTitleRule rule = new BatchedWithholdingThresholdRequiredTitleRule("batched withholding threshold needs this field");
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedWithholdingEstimateRequiredCodeRule rule = new BatchedWithholdingEstimateRequiredCodeRule("batched withholding estimate needs this field");
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

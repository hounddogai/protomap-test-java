package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedWithholdingEstimateRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        BatchedWithholdingEstimateRequiredChecksumRule rule = new BatchedWithholdingEstimateRequiredChecksumRule("batched withholding estimate needs an entry");
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

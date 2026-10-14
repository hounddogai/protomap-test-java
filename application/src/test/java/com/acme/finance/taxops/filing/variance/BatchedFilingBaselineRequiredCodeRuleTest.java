package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFilingBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedFilingBaselineRequiredCodeRule rule = new BatchedFilingBaselineRequiredCodeRule("batched filing baseline needs a value");
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedFilingBaselineRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        BatchedFilingBaselineRequiredSegmentRule rule = new BatchedFilingBaselineRequiredSegmentRule("batched filing baseline needs a value");
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedFilingBaselineDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        BatchedFilingBaselineDurationMinutesRangeRule rule = new BatchedFilingBaselineDurationMinutesRangeRule(80, 1000);
        BatchedFilingBaseline item = BatchedFilingBaselines.newBatchedFilingBaseline("x", "y");
        item.setDurationMinutes(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

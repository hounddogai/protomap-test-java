package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAmortizationSummaryLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        BatchedAmortizationSummaryLabelLengthRule rule = new BatchedAmortizationSummaryLabelLengthRule(255);
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

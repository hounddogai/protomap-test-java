package com.acme.finance.leasing.amortization.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedAmortizationSummaryRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        BatchedAmortizationSummaryRequiredCountryRule rule = new BatchedAmortizationSummaryRequiredCountryRule("batched amortization summary needs a value");
        BatchedAmortizationSummary item = BatchedAmortizationSummaries.newBatchedAmortizationSummary("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

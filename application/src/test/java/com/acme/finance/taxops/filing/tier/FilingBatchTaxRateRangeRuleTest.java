package com.acme.finance.taxops.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBatchTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        FilingBatchTaxRateRangeRule rule = new FilingBatchTaxRateRangeRule(8.4, 165.3);
        FilingBatch item = FilingBatches.newFilingBatch("x", "y");
        item.setTaxRate(166.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

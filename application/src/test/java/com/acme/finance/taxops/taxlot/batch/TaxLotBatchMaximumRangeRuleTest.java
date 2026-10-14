package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotBatchMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        TaxLotBatchMaximumRangeRule rule = new TaxLotBatchMaximumRangeRule(4.1, 4990.5);
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("x", "y");
        item.setMaximum(4992.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

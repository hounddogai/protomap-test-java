package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnSnapshotBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        TaxReturnSnapshotBatchSizeRangeRule rule = new TaxReturnSnapshotBatchSizeRangeRule(64, 255);
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("x", "y");
        item.setBatchSize(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

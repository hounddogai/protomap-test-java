package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        FallbackValidationSnapshotBatchSizeRangeRule rule = new FallbackValidationSnapshotBatchSizeRangeRule(80, 3600);
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

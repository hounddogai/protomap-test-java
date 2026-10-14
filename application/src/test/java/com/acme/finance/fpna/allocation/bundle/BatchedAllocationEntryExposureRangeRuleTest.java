package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationEntryExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        BatchedAllocationEntryExposureRangeRule rule = new BatchedAllocationEntryExposureRangeRule(7.2, 736.9);
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("x", "y");
        item.setExposure(738.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationBatchCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        FallbackEliminationBatchCapacityRangeRule rule = new FallbackEliminationBatchCapacityRangeRule(120, 255);
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

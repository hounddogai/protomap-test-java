package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationExceptionBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        FallbackEliminationExceptionBatchSizeRangeRule rule = new FallbackEliminationExceptionBatchSizeRangeRule(32, 3600);
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

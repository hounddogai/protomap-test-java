package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingEliminationExceptionBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PendingEliminationExceptionBatchSizeRangeRule rule = new PendingEliminationExceptionBatchSizeRangeRule(32, 3600);
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

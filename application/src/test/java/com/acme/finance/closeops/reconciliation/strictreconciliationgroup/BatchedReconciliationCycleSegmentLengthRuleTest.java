package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationCycleSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        BatchedReconciliationCycleSegmentLengthRule rule = new BatchedReconciliationCycleSegmentLengthRule(255);
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

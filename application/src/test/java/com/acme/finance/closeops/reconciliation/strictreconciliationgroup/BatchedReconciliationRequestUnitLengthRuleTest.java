package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationRequestUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        BatchedReconciliationRequestUnitLengthRule rule = new BatchedReconciliationRequestUnitLengthRule(64);
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("x", "y");
        item.setUnit("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

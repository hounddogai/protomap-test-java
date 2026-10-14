package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationRequestContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        BatchedReconciliationRequestContactEmailLengthRule rule = new BatchedReconciliationRequestContactEmailLengthRule(86400);
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("x", "y");
        item.setContactEmail("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

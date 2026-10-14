package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationCycleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        BatchedReconciliationCycleCounterpartyLengthRule rule = new BatchedReconciliationCycleCounterpartyLengthRule(80);
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("x", "y");
        item.setCounterparty("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

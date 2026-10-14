package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedReconciliationCycleCodeLengthRule rule = new BatchedReconciliationCycleCodeLengthRule(32);
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

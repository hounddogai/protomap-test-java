package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedReconciliationCycleRequiredCodeRule rule = new BatchedReconciliationCycleRequiredCodeRule("batched reconciliation cycle needs a value");
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

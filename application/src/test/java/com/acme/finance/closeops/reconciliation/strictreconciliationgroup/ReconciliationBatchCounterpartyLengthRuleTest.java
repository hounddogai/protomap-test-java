package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationBatchCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        ReconciliationBatchCounterpartyLengthRule rule = new ReconciliationBatchCounterpartyLengthRule(1000);
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("x", "y");
        item.setCounterparty("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

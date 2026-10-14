package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationBatchRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ReconciliationBatchRequiredCounterpartyRule rule = new ReconciliationBatchRequiredCounterpartyRule("reconciliation batch needs an entry");
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

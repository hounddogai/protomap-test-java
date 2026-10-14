package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationBatchRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        ReconciliationBatchRequiredEntityCodeRule rule = new ReconciliationBatchRequiredEntityCodeRule("reconciliation batch needs a value");
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

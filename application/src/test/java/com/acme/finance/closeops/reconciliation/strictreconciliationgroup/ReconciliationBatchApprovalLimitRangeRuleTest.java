package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBatchApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        ReconciliationBatchApprovalLimitRangeRule rule = new ReconciliationBatchApprovalLimitRangeRule(0.2, 3882.3);
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("x", "y");
        item.setApprovalLimit(3883.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

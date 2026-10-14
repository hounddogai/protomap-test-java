package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationRequestTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        BatchedReconciliationRequestTaxRateRangeRule rule = new BatchedReconciliationRequestTaxRateRangeRule(4.0, 2594.8);
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("x", "y");
        item.setTaxRate(2596.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

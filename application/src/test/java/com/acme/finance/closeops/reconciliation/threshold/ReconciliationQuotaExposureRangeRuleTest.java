package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationQuotaExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ReconciliationQuotaExposureRangeRule rule = new ReconciliationQuotaExposureRangeRule(4.8, 2653.7);
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("x", "y");
        item.setExposure(2655.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

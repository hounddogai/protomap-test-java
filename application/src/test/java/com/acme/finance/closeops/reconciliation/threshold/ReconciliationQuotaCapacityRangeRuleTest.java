package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationQuotaCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ReconciliationQuotaCapacityRangeRule rule = new ReconciliationQuotaCapacityRangeRule(120, 86400);
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

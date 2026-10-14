package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualQuotaRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        AccrualQuotaRetriesRangeRule rule = new AccrualQuotaRetriesRangeRule(80, 1000);
        AccrualQuota item = AccrualQuotas.newAccrualQuota("x", "y");
        item.setRetries(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

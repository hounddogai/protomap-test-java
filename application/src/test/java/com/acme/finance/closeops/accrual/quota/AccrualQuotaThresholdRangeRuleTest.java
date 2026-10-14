package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualQuotaThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        AccrualQuotaThresholdRangeRule rule = new AccrualQuotaThresholdRangeRule(3.1, 4898.6);
        AccrualQuota item = AccrualQuotas.newAccrualQuota("x", "y");
        item.setThreshold(4900.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

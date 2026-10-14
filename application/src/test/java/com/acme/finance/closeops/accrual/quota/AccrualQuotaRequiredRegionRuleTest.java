package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualQuotaRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        AccrualQuotaRequiredRegionRule rule = new AccrualQuotaRequiredRegionRule("accrual quota needs a value");
        AccrualQuota item = AccrualQuotas.newAccrualQuota("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

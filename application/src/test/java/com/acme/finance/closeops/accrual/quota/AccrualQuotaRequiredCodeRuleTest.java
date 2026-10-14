package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualQuotaRequiredCodeRule rule = new AccrualQuotaRequiredCodeRule("accrual quota needs an entry");
        AccrualQuota item = AccrualQuotas.newAccrualQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

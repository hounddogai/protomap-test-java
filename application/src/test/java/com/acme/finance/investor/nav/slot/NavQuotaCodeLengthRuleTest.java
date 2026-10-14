package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavQuotaCodeLengthRule rule = new NavQuotaCodeLengthRule(3600);
        NavQuota item = NavQuotas.newNavQuota("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

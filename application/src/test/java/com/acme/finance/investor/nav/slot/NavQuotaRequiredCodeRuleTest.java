package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NavQuotaRequiredCodeRule rule = new NavQuotaRequiredCodeRule("nav quota needs an entry");
        NavQuota item = NavQuotas.newNavQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

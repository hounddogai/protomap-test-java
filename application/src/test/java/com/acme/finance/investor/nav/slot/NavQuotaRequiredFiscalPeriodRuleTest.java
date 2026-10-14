package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavQuotaRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        NavQuotaRequiredFiscalPeriodRule rule = new NavQuotaRequiredFiscalPeriodRule("nav quota needs this field");
        NavQuota item = NavQuotas.newNavQuota("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

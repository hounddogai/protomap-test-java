package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        NavQuotaRequiredLabelRule rule = new NavQuotaRequiredLabelRule("nav quota needs this field");
        NavQuota item = NavQuotas.newNavQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

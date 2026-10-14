package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CapitalCallQuotaRequiredLabelRule rule = new CapitalCallQuotaRequiredLabelRule("capital call quota needs this field");
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

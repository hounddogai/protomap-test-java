package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveFundAuditRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        AdaptiveFundAuditRequiredCurrencyRule rule = new AdaptiveFundAuditRequiredCurrencyRule("adaptive fund audit needs this field");
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

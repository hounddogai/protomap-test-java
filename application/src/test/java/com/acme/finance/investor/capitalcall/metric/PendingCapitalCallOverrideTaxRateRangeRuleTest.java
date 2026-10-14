package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCapitalCallOverrideTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PendingCapitalCallOverrideTaxRateRangeRule rule = new PendingCapitalCallOverrideTaxRateRangeRule(5.8, 2819.6);
        PendingCapitalCallOverride item = PendingCapitalCallOverrides.newPendingCapitalCallOverride("x", "y");
        item.setTaxRate(2821.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

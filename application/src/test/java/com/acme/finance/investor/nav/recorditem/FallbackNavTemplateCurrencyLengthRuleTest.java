package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackNavTemplateCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        FallbackNavTemplateCurrencyLengthRule rule = new FallbackNavTemplateCurrencyLengthRule(1000);
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("x", "y");
        item.setCurrency("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

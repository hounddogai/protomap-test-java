package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackNavRuleRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        FallbackNavRuleRequiredFiscalPeriodRule rule = new FallbackNavRuleRequiredFiscalPeriodRule("fallback nav rule needs this field");
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

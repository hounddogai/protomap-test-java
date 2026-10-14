package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackNavRuleFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        FallbackNavRuleFiscalPeriodLengthRule rule = new FallbackNavRuleFiscalPeriodLengthRule(16);
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("x", "y");
        item.setFiscalPeriod("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

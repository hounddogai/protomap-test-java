package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallTemplateFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        CapitalCallTemplateFiscalPeriodLengthRule rule = new CapitalCallTemplateFiscalPeriodLengthRule(86400);
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("x", "y");
        item.setFiscalPeriod("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

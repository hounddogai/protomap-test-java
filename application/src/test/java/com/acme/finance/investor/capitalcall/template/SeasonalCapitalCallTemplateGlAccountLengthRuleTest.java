package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCapitalCallTemplateGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        SeasonalCapitalCallTemplateGlAccountLengthRule rule = new SeasonalCapitalCallTemplateGlAccountLengthRule(120);
        SeasonalCapitalCallTemplate item = SeasonalCapitalCallTemplates.newSeasonalCapitalCallTemplate("x", "y");
        item.setGlAccount("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

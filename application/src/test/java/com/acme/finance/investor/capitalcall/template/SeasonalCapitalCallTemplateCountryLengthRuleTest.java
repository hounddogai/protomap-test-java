package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCapitalCallTemplateCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        SeasonalCapitalCallTemplateCountryLengthRule rule = new SeasonalCapitalCallTemplateCountryLengthRule(1000);
        SeasonalCapitalCallTemplate item = SeasonalCapitalCallTemplates.newSeasonalCapitalCallTemplate("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

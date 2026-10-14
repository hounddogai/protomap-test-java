package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCashPositionTemplateCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        SeasonalCashPositionTemplateCurrencyLengthRule rule = new SeasonalCashPositionTemplateCurrencyLengthRule(120);
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

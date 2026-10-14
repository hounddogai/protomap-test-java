package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotForecastTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxLotForecastTitleLengthRule rule = new TaxLotForecastTitleLengthRule(1000);
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotForecastRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        TaxLotForecastRequiredContactEmailRule rule = new TaxLotForecastRequiredContactEmailRule("tax lot forecast needs a value");
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

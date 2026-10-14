package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotForecastRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        TaxLotForecastRequiredCounterpartyRule rule = new TaxLotForecastRequiredCounterpartyRule("tax lot forecast needs a value");
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

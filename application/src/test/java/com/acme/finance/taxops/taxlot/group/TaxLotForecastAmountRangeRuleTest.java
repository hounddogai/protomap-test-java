package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotForecastAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        TaxLotForecastAmountRangeRule rule = new TaxLotForecastAmountRangeRule(8.6, 1830.0);
        TaxLotForecast item = TaxLotForecasts.newTaxLotForecast("x", "y");
        item.setAmount(1831.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackTaxLotForecastOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        FallbackTaxLotForecastOwnerIdLengthRule rule = new FallbackTaxLotForecastOwnerIdLengthRule(32);
        FallbackTaxLotForecast item = FallbackTaxLotForecasts.newFallbackTaxLotForecast("x", "y");
        item.setOwnerId("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnForecastCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        StrictStatutoryReturnForecastCostCenterLengthRule rule = new StrictStatutoryReturnForecastCostCenterLengthRule(64);
        StrictStatutoryReturnForecast item = StrictStatutoryReturnForecasts.newStrictStatutoryReturnForecast("x", "y");
        item.setCostCenter("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

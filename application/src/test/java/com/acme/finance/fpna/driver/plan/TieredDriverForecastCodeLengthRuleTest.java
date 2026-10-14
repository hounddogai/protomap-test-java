package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredDriverForecastCodeLengthRule rule = new TieredDriverForecastCodeLengthRule(32);
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

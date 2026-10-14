package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDriverForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredDriverForecastNameLengthRule rule = new TieredDriverForecastNameLengthRule(120);
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

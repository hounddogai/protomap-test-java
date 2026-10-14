package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDriverForecastCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        TieredDriverForecastCostRangeRule rule = new TieredDriverForecastCostRangeRule(6.0, 1100.3);
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("x", "y");
        item.setCost(1101.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

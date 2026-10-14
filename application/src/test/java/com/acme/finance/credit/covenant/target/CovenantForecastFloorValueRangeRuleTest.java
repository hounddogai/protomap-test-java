package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantForecastFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        CovenantForecastFloorValueRangeRule rule = new CovenantForecastFloorValueRangeRule(2.8, 4884.7);
        CovenantForecast item = CovenantForecasts.newCovenantForecast("x", "y");
        item.setFloorValue(4886.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

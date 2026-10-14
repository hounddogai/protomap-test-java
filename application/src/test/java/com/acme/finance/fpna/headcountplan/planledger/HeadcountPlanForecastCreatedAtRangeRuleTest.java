package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanForecastCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        HeadcountPlanForecastCreatedAtRangeRule rule = new HeadcountPlanForecastCreatedAtRangeRule(16, 255);
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("x", "y");
        item.setCreatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

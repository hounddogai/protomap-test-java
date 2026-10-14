package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanForecastRequiredCodeRule rule = new HeadcountPlanForecastRequiredCodeRule("headcount plan forecast needs this field");
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

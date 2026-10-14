package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanForecastRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        HeadcountPlanForecastRequiredRegionRule rule = new HeadcountPlanForecastRequiredRegionRule("headcount plan forecast needs an entry");
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

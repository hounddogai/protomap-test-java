package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingForecastTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RollingForecastTargetRequiredLabelRule rule = new RollingForecastTargetRequiredLabelRule("rolling forecast target needs this field");
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

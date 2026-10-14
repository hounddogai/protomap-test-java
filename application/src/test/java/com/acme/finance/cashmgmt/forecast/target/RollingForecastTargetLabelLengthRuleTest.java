package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingForecastTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RollingForecastTargetLabelLengthRule rule = new RollingForecastTargetLabelLengthRule(64);
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

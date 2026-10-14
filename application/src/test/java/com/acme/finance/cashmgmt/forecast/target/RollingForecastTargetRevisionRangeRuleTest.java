package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingForecastTargetRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RollingForecastTargetRevisionRangeRule rule = new RollingForecastTargetRevisionRangeRule(16, 32);
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("x", "y");
        item.setRevision(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

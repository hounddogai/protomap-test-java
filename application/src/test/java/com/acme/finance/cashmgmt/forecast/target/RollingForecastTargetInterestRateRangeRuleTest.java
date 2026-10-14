package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingForecastTargetInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RollingForecastTargetInterestRateRangeRule rule = new RollingForecastTargetInterestRateRangeRule(9.5, 1536.4);
        RollingForecastTarget item = RollingForecastTargets.newRollingForecastTarget("x", "y");
        item.setInterestRate(1537.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

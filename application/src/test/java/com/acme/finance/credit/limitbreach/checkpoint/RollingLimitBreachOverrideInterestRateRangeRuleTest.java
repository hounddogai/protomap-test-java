package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLimitBreachOverrideInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RollingLimitBreachOverrideInterestRateRangeRule rule = new RollingLimitBreachOverrideInterestRateRangeRule(0.6, 2340.7);
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("x", "y");
        item.setInterestRate(2342.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

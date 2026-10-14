package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachTierExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        LimitBreachTierExposureRangeRule rule = new LimitBreachTierExposureRangeRule(7.1, 4668.5);
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("x", "y");
        item.setExposure(4670.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

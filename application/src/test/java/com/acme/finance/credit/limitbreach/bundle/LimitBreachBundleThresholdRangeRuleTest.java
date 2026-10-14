package com.acme.finance.credit.limitbreach.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachBundleThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        LimitBreachBundleThresholdRangeRule rule = new LimitBreachBundleThresholdRangeRule(2.8, 1822.3);
        LimitBreachBundle item = LimitBreachBundles.newLimitBreachBundle("x", "y");
        item.setThreshold(1823.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

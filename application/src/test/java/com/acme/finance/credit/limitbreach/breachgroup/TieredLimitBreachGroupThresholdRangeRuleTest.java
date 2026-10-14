package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        TieredLimitBreachGroupThresholdRangeRule rule = new TieredLimitBreachGroupThresholdRangeRule(5.0, 3184.7);
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("x", "y");
        item.setThreshold(3186.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        TieredLimitBreachGroupAttemptsRangeRule rule = new TieredLimitBreachGroupAttemptsRangeRule(64, 255);
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("x", "y");
        item.setAttempts(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

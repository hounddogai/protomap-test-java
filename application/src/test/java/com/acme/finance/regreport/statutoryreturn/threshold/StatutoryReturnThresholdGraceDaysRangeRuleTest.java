package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnThresholdGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        StatutoryReturnThresholdGraceDaysRangeRule rule = new StatutoryReturnThresholdGraceDaysRangeRule(255, 86400);
        StatutoryReturnThreshold item = StatutoryReturnThresholds.newStatutoryReturnThreshold("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

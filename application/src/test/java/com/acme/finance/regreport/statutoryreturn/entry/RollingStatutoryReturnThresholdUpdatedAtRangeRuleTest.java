package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnThresholdUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        RollingStatutoryReturnThresholdUpdatedAtRangeRule rule = new RollingStatutoryReturnThresholdUpdatedAtRangeRule(16, 255);
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

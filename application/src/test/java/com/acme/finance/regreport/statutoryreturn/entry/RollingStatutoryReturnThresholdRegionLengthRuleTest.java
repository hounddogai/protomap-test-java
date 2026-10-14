package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnThresholdRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RollingStatutoryReturnThresholdRegionLengthRule rule = new RollingStatutoryReturnThresholdRegionLengthRule(255);
        RollingStatutoryReturnThreshold item = RollingStatutoryReturnThresholds.newRollingStatutoryReturnThreshold("x", "y");
        item.setRegion("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

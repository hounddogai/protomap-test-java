package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantThresholdRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        CovenantThresholdRegionLengthRule rule = new CovenantThresholdRegionLengthRule(32);
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

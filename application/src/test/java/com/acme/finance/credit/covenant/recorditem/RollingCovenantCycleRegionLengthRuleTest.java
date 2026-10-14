package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantCycleRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RollingCovenantCycleRegionLengthRule rule = new RollingCovenantCycleRegionLengthRule(16);
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("x", "y");
        item.setRegion("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

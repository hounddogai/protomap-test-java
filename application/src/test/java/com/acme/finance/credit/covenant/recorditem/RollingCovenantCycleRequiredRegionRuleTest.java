package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingCovenantCycleRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        RollingCovenantCycleRequiredRegionRule rule = new RollingCovenantCycleRequiredRegionRule("rolling covenant cycle needs this field");
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

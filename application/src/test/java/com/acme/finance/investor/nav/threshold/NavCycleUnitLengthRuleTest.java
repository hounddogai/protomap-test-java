package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavCycleUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        NavCycleUnitLengthRule rule = new NavCycleUnitLengthRule(3600);
        NavCycle item = NavCycles.newNavCycle("x", "y");
        item.setUnit("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

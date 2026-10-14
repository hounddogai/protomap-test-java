package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepCycleLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        SweepCycleLocaleLengthRule rule = new SweepCycleLocaleLengthRule(32);
        SweepCycle item = SweepCycles.newSweepCycle("x", "y");
        item.setLocale("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

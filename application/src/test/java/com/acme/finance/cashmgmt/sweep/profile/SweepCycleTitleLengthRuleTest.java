package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SweepCycleTitleLengthRule rule = new SweepCycleTitleLengthRule(32);
        SweepCycle item = SweepCycles.newSweepCycle("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

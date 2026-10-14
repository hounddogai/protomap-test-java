package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSweepCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictSweepCycleLabelLengthRule rule = new StrictSweepCycleLabelLengthRule(255);
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

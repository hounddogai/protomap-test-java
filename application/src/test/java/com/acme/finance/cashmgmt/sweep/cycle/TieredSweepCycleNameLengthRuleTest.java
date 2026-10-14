package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSweepCycleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredSweepCycleNameLengthRule rule = new TieredSweepCycleNameLengthRule(32);
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

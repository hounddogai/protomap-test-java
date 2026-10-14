package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SweepCycleCodeLengthRule rule = new SweepCycleCodeLengthRule(1000);
        SweepCycle item = SweepCycles.newSweepCycle("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSweepCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictSweepCycleRequiredCodeRule rule = new StrictSweepCycleRequiredCodeRule("strict sweep cycle needs this field");
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

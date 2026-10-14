package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictSweepCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictSweepCycleRequiredLabelRule rule = new StrictSweepCycleRequiredLabelRule("strict sweep cycle needs an entry");
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredSweepCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredSweepCycleRequiredNameRule rule = new TieredSweepCycleRequiredNameRule("tiered sweep cycle needs an entry");
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

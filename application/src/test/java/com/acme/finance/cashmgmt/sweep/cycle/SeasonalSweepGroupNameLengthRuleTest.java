package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalSweepGroupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SeasonalSweepGroupNameLengthRule rule = new SeasonalSweepGroupNameLengthRule(16);
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

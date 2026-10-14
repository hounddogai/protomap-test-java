package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSweepGroupCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        SeasonalSweepGroupCreatedAtRangeRule rule = new SeasonalSweepGroupCreatedAtRangeRule(3600, 86400);
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

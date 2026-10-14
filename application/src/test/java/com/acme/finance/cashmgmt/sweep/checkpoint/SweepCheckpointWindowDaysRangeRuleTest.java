package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepCheckpointWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        SweepCheckpointWindowDaysRangeRule rule = new SweepCheckpointWindowDaysRangeRule(80, 120);
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("x", "y");
        item.setWindowDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

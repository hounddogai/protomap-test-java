package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SweepCheckpointRequiredTitleRule rule = new SweepCheckpointRequiredTitleRule("sweep checkpoint needs a value");
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

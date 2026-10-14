package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSnapshotRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ScheduleSnapshotRatioRangeRule rule = new ScheduleSnapshotRatioRangeRule(0.9, 1114.4);
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("x", "y");
        item.setRatio(1115.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

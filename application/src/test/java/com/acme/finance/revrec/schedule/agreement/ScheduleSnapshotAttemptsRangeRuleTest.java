package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleSnapshotAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        ScheduleSnapshotAttemptsRangeRule rule = new ScheduleSnapshotAttemptsRangeRule(255, 1000);
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

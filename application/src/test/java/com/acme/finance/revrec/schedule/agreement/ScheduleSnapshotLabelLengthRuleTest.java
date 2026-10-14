package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleSnapshotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ScheduleSnapshotLabelLengthRule rule = new ScheduleSnapshotLabelLengthRule(86400);
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

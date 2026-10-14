package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleSnapshotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleSnapshotRequiredCodeRule rule = new ScheduleSnapshotRequiredCodeRule("schedule snapshot needs a value");
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleCheckpointRequiredCodeRule rule = new ScheduleCheckpointRequiredCodeRule("schedule checkpoint needs a value");
        ScheduleCheckpoint item = ScheduleCheckpoints.newScheduleCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

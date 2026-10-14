package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleOverrideRequiredCodeRule rule = new ScheduleOverrideRequiredCodeRule("schedule override needs an entry");
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

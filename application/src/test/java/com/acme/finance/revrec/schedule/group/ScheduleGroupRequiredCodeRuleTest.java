package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleGroupRequiredCodeRule rule = new ScheduleGroupRequiredCodeRule("schedule group needs a value");
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

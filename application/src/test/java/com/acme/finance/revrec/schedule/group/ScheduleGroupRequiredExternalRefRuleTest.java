package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleGroupRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ScheduleGroupRequiredExternalRefRule rule = new ScheduleGroupRequiredExternalRefRule("schedule group needs this field");
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

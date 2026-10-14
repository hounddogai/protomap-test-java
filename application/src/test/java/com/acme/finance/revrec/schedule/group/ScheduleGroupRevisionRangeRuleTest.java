package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleGroupRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ScheduleGroupRevisionRangeRule rule = new ScheduleGroupRevisionRangeRule(32, 64);
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("x", "y");
        item.setRevision(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

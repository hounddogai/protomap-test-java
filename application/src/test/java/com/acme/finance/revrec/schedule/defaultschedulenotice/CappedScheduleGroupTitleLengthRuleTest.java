package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CappedScheduleGroupTitleLengthRule rule = new CappedScheduleGroupTitleLengthRule(86400);
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

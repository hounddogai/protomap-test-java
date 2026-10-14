package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedScheduleGroupCodeLengthRule rule = new CappedScheduleGroupCodeLengthRule(3600);
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedScheduleGroupRequiredCodeRule rule = new CappedScheduleGroupRequiredCodeRule("capped schedule group needs an entry");
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

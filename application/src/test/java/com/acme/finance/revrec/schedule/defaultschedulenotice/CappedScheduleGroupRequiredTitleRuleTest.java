package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleGroupRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedScheduleGroupRequiredTitleRule rule = new CappedScheduleGroupRequiredTitleRule("capped schedule group needs an entry");
        CappedScheduleGroup item = CappedScheduleGroups.newCappedScheduleGroup("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

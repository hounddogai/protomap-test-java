package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleItemRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleItemRequiredCodeRule rule = new ScheduleItemRequiredCodeRule("schedule item needs this field");
        ScheduleItem item = ScheduleItems.newScheduleItem("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

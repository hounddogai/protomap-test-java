package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleItemRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduleItemRequiredTitleRule rule = new ScheduleItemRequiredTitleRule("schedule item needs a value");
        ScheduleItem item = ScheduleItems.newScheduleItem("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

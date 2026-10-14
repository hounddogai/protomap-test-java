package com.acme.finance.revrec.schedule.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleSlotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduleSlotRequiredNameRule rule = new ScheduleSlotRequiredNameRule("schedule slot needs this field");
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

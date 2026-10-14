package com.acme.finance.revrec.schedule.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleSlotExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ScheduleSlotExternalRefLengthRule rule = new ScheduleSlotExternalRefLengthRule(64);
        ScheduleSlot item = ScheduleSlots.newScheduleSlot("x", "y");
        item.setExternalRef("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

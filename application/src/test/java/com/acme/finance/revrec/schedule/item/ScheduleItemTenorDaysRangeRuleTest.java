package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleItemTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ScheduleItemTenorDaysRangeRule rule = new ScheduleItemTenorDaysRangeRule(16, 32);
        ScheduleItem item = ScheduleItems.newScheduleItem("x", "y");
        item.setTenorDays(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

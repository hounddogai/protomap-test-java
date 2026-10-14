package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleWindowDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduleWindowDiscountRangeRule rule = new ScheduleWindowDiscountRangeRule(7.1, 4579.8);
        ScheduleWindow item = ScheduleWindows.newScheduleWindow("x", "y");
        item.setDiscount(4581.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

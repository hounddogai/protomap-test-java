package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleOverrideDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduleOverrideDiscountRangeRule rule = new ScheduleOverrideDiscountRangeRule(4.9, 4621.7);
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("x", "y");
        item.setDiscount(4623.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

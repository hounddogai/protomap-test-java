package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseScheduleAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        PeriodCloseScheduleAmountRangeRule rule = new PeriodCloseScheduleAmountRangeRule(8.6, 2677.7);
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("x", "y");
        item.setAmount(2679.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

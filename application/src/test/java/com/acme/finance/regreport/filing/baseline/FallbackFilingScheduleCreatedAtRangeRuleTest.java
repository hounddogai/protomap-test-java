package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackFilingScheduleCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        FallbackFilingScheduleCreatedAtRangeRule rule = new FallbackFilingScheduleCreatedAtRangeRule(1000, 3600);
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

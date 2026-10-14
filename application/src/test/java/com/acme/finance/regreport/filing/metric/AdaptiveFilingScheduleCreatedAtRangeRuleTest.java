package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveFilingScheduleCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        AdaptiveFilingScheduleCreatedAtRangeRule rule = new AdaptiveFilingScheduleCreatedAtRangeRule(255, 1000);
        AdaptiveFilingSchedule item = AdaptiveFilingSchedules.newAdaptiveFilingSchedule("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

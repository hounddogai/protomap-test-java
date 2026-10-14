package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleOverrideRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ScheduleOverrideRateRangeRule rule = new ScheduleOverrideRateRangeRule(4.4, 2616.6);
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("x", "y");
        item.setRate(2618.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

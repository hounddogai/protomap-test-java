package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTargetInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        ScheduleTargetInterestRateRangeRule rule = new ScheduleTargetInterestRateRangeRule(6.7, 1369.5);
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("x", "y");
        item.setInterestRate(1371.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionScheduleRequiredCodeRule rule = new DistributionScheduleRequiredCodeRule("distribution schedule needs this field");
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.investor.distribution.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionScheduleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DistributionScheduleRequiredNameRule rule = new DistributionScheduleRequiredNameRule("distribution schedule needs a value");
        DistributionSchedule item = DistributionSchedules.newDistributionSchedule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

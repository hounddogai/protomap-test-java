package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedAllocationScheduleRequiredCodeRule rule = new WeightedAllocationScheduleRequiredCodeRule("weighted allocation schedule needs this field");
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

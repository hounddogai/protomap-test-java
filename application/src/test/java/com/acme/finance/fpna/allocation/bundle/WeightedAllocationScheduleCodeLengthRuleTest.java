package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedAllocationScheduleCodeLengthRule rule = new WeightedAllocationScheduleCodeLengthRule(64);
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

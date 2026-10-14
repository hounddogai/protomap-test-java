package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAllocationScheduleRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        WeightedAllocationScheduleRequiredDescriptionRule rule = new WeightedAllocationScheduleRequiredDescriptionRule("weighted allocation schedule needs an entry");
        WeightedAllocationSchedule item = WeightedAllocationSchedules.newWeightedAllocationSchedule("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

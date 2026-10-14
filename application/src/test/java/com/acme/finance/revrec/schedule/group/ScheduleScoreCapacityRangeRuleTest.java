package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleScoreCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ScheduleScoreCapacityRangeRule rule = new ScheduleScoreCapacityRangeRule(32, 1000);
        ScheduleScore item = ScheduleScores.newScheduleScore("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

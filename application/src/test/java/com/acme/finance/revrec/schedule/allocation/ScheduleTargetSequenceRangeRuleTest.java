package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleTargetSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ScheduleTargetSequenceRangeRule rule = new ScheduleTargetSequenceRangeRule(3600, 86400);
        ScheduleTarget item = ScheduleTargets.newScheduleTarget("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleAssignmentScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AdaptiveScheduleAssignmentScoreRangeRule rule = new AdaptiveScheduleAssignmentScoreRangeRule(3.2, 1221.3);
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("x", "y");
        item.setScore(1222.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

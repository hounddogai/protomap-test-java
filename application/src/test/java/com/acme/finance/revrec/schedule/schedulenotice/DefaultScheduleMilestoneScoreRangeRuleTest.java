package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        DefaultScheduleMilestoneScoreRangeRule rule = new DefaultScheduleMilestoneScoreRangeRule(5.7, 4859.4);
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("x", "y");
        item.setScore(4860.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

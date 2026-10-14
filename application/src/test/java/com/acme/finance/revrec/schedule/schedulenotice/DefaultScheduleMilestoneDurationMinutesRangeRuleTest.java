package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        DefaultScheduleMilestoneDurationMinutesRangeRule rule = new DefaultScheduleMilestoneDurationMinutesRangeRule(120, 255);
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

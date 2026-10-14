package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultScheduleMilestoneLabelLengthRule rule = new DefaultScheduleMilestoneLabelLengthRule(16);
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

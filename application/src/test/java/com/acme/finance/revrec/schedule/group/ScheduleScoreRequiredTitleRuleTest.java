package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleScoreRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduleScoreRequiredTitleRule rule = new ScheduleScoreRequiredTitleRule("schedule score needs this field");
        ScheduleScore item = ScheduleScores.newScheduleScore("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

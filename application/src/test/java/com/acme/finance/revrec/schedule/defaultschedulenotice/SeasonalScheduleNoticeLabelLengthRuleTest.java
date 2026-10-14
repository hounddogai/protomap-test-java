package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalScheduleNoticeLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalScheduleNoticeLabelLengthRule rule = new SeasonalScheduleNoticeLabelLengthRule(1000);
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

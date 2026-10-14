package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalScheduleNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalScheduleNoticeRequiredLabelRule rule = new SeasonalScheduleNoticeRequiredLabelRule("seasonal schedule notice needs a value");
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

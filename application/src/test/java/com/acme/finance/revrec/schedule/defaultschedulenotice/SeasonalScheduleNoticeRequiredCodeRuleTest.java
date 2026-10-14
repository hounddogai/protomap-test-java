package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalScheduleNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalScheduleNoticeRequiredCodeRule rule = new SeasonalScheduleNoticeRequiredCodeRule("seasonal schedule notice needs a value");
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalScheduleNoticeRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        SeasonalScheduleNoticeRequiredCategoryRule rule = new SeasonalScheduleNoticeRequiredCategoryRule("seasonal schedule notice needs an entry");
        SeasonalScheduleNotice item = SeasonalScheduleNotices.newSeasonalScheduleNotice("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

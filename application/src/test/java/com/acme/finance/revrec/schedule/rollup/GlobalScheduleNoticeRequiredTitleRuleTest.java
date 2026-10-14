package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScheduleNoticeRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalScheduleNoticeRequiredTitleRule rule = new GlobalScheduleNoticeRequiredTitleRule("global schedule notice needs an entry");
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

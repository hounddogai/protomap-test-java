package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScheduleNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalScheduleNoticeRequiredLabelRule rule = new GlobalScheduleNoticeRequiredLabelRule("global schedule notice needs this field");
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

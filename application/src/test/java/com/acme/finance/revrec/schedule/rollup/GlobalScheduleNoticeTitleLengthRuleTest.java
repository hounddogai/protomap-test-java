package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScheduleNoticeTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalScheduleNoticeTitleLengthRule rule = new GlobalScheduleNoticeTitleLengthRule(80);
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

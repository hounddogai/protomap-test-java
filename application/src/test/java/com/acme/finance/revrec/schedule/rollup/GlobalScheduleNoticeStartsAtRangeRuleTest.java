package com.acme.finance.revrec.schedule.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalScheduleNoticeStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        GlobalScheduleNoticeStartsAtRangeRule rule = new GlobalScheduleNoticeStartsAtRangeRule(32, 120);
        GlobalScheduleNotice item = GlobalScheduleNotices.newGlobalScheduleNotice("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPeriodCloseNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalPeriodCloseNoticeCodeLengthRule rule = new GlobalPeriodCloseNoticeCodeLengthRule(3600);
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

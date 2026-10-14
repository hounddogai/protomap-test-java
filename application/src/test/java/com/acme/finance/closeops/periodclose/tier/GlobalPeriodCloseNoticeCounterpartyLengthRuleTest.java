package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPeriodCloseNoticeCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        GlobalPeriodCloseNoticeCounterpartyLengthRule rule = new GlobalPeriodCloseNoticeCounterpartyLengthRule(3600);
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("x", "y");
        item.setCounterparty("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

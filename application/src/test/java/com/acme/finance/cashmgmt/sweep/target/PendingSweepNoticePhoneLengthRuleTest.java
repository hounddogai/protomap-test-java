package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSweepNoticePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        PendingSweepNoticePhoneLengthRule rule = new PendingSweepNoticePhoneLengthRule(120);
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

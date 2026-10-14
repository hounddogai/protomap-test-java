package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSweepNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PendingSweepNoticeNameLengthRule rule = new PendingSweepNoticeNameLengthRule(64);
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

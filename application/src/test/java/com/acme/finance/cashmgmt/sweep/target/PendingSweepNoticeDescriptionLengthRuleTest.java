package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSweepNoticeDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PendingSweepNoticeDescriptionLengthRule rule = new PendingSweepNoticeDescriptionLengthRule(86400);
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

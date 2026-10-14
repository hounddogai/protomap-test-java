package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingSweepNoticeRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PendingSweepNoticeRequiredPhoneRule rule = new PendingSweepNoticeRequiredPhoneRule("pending sweep notice needs this field");
        PendingSweepNotice item = PendingSweepNotices.newPendingSweepNotice("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

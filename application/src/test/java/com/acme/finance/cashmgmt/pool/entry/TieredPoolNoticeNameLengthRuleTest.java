package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPoolNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredPoolNoticeNameLengthRule rule = new TieredPoolNoticeNameLengthRule(80);
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

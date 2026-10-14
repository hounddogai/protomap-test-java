package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPoolNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredPoolNoticeCodeLengthRule rule = new TieredPoolNoticeCodeLengthRule(120);
        TieredPoolNotice item = TieredPoolNotices.newTieredPoolNotice("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

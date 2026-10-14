package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPoolOverrideTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictPoolOverrideTitleLengthRule rule = new StrictPoolOverrideTitleLengthRule(64);
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

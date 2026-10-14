package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRequestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PoolRequestLabelLengthRule rule = new PoolRequestLabelLengthRule(64);
        PoolRequest item = PoolRequests.newPoolRequest("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

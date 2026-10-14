package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRuleChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PoolRuleChannelLengthRule rule = new PoolRuleChannelLengthRule(255);
        PoolRule item = PoolRules.newPoolRule("x", "y");
        item.setChannel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

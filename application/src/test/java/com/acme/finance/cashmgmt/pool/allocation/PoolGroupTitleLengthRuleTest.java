package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolGroupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PoolGroupTitleLengthRule rule = new PoolGroupTitleLengthRule(255);
        PoolGroup item = PoolGroups.newPoolGroup("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

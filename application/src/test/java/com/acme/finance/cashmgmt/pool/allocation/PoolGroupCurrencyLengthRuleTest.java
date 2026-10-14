package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolGroupCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        PoolGroupCurrencyLengthRule rule = new PoolGroupCurrencyLengthRule(80);
        PoolGroup item = PoolGroups.newPoolGroup("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

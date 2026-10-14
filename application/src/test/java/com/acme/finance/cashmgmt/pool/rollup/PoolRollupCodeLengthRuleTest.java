package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolRollupCodeLengthRule rule = new PoolRollupCodeLengthRule(1000);
        PoolRollup item = PoolRollups.newPoolRollup("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

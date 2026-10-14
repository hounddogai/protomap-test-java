package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolRollupRequiredCodeRule rule = new PoolRollupRequiredCodeRule("pool rollup needs an entry");
        PoolRollup item = PoolRollups.newPoolRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

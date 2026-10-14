package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PoolRollupRequiredNameRule rule = new PoolRollupRequiredNameRule("pool rollup needs a value");
        PoolRollup item = PoolRollups.newPoolRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

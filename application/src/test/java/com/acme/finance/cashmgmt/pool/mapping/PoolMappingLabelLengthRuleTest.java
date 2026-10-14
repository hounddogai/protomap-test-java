package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolMappingLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PoolMappingLabelLengthRule rule = new PoolMappingLabelLengthRule(16);
        PoolMapping item = PoolMappings.newPoolMapping("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

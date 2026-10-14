package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolMappingRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PoolMappingRequiredLabelRule rule = new PoolMappingRequiredLabelRule("pool mapping needs this field");
        PoolMapping item = PoolMappings.newPoolMapping("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

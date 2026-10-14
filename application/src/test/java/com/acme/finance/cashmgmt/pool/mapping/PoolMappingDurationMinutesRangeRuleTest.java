package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolMappingDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PoolMappingDurationMinutesRangeRule rule = new PoolMappingDurationMinutesRangeRule(64, 80);
        PoolMapping item = PoolMappings.newPoolMapping("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

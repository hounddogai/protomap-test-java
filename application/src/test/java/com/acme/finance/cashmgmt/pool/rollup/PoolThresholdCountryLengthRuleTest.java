package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolThresholdCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        PoolThresholdCountryLengthRule rule = new PoolThresholdCountryLengthRule(16);
        PoolThreshold item = PoolThresholds.newPoolThreshold("x", "y");
        item.setCountry("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

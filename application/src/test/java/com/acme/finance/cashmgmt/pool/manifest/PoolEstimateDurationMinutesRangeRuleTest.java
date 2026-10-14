package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolEstimateDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        PoolEstimateDurationMinutesRangeRule rule = new PoolEstimateDurationMinutesRangeRule(16, 64);
        PoolEstimate item = PoolEstimates.newPoolEstimate("x", "y");
        item.setDurationMinutes(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

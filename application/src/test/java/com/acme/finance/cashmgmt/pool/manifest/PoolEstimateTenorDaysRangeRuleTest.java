package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolEstimateTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        PoolEstimateTenorDaysRangeRule rule = new PoolEstimateTenorDaysRangeRule(80, 255);
        PoolEstimate item = PoolEstimates.newPoolEstimate("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

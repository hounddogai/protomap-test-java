package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolEstimateMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PoolEstimateMarginRangeRule rule = new PoolEstimateMarginRangeRule(5.5, 1657.9);
        PoolEstimate item = PoolEstimates.newPoolEstimate("x", "y");
        item.setMargin(1659.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}

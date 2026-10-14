package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PoolEstimateRequiredCodeRule rule = new PoolEstimateRequiredCodeRule("pool estimate needs a value");
        PoolEstimate item = PoolEstimates.newPoolEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

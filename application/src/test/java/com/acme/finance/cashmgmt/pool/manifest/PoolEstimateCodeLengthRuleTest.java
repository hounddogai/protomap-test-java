package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolEstimateCodeLengthRule rule = new PoolEstimateCodeLengthRule(32);
        PoolEstimate item = PoolEstimates.newPoolEstimate("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolBaselineCodeLengthRule rule = new PoolBaselineCodeLengthRule(1000);
        PoolBaseline item = PoolBaselines.newPoolBaseline("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

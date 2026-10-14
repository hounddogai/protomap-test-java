package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PoolRuleCodeLengthRule rule = new PoolRuleCodeLengthRule(16);
        PoolRule item = PoolRules.newPoolRule("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

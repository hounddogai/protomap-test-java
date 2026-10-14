package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultLiquidityRollupCodeLengthRule rule = new DefaultLiquidityRollupCodeLengthRule(120);
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}

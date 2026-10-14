package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultLiquidityRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultLiquidityRollupRequiredCodeRule rule = new DefaultLiquidityRollupRequiredCodeRule("default liquidity rollup needs an entry");
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

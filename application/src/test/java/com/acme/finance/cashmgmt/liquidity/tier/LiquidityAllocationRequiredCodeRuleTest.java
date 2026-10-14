package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LiquidityAllocationRequiredCodeRule rule = new LiquidityAllocationRequiredCodeRule("liquidity allocation needs an entry");
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}

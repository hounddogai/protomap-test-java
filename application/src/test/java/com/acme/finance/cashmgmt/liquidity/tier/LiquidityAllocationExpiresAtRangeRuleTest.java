package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityAllocationExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        LiquidityAllocationExpiresAtRangeRule rule = new LiquidityAllocationExpiresAtRangeRule(3600, 3600);
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("x", "y");
        item.setExpiresAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
